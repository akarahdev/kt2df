package dev.akarah.kt2df.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.NumberItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.ParameterItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.PhantomItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.StringItem
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.VarItem
import dev.akarah.kt2df.compiler.compiler.codegen.CodegenCtx
import dev.akarah.kt2df.compiler.compiler.codegen.elseBlock
import dev.akarah.kt2df.compiler.compiler.codegen.ifVar
import dev.akarah.kt2df.compiler.compiler.codegen.repeat
import dev.akarah.kt2df.compiler.compiler.optimizations.ConditionSimplification
import dev.akarah.kt2df.compiler.compiler.optimizations.CopyElision
import dev.akarah.kt2df.compiler.compiler.optimizations.DeadFunctionElimination
import dev.akarah.kt2df.compiler.compiler.optimizations.FunctionInlining
import dev.akarah.kt2df.compiler.compiler.optimizations.PhantomElimination
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateSplitting
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class OptimizationsTest {
    private val ret = ParameterItem("return", DfType.VARIABLE)

    private fun param(name: String) = ParameterItem("local-$name", DfType.ANY)

    private fun template(name: String, vararg params: ParameterItem, body: CodegenCtx.() -> Unit): CodeData {
        val ctx = CodegenCtx()
        ctx.function(name, params.toList())
        ctx.body()
        return CodeData(ctx.blocks)
    }

    private fun CodegenCtx.set(target: VarItem, value: VarItem) =
        setVar("=", args { singleton(target); singleton(value) })

    private fun CodegenCtx.log(vararg values: VarItem) = playerAction("SendMessage", args { plural(*values) })

    private fun optimize(templates: List<CodeData>, vararg passes: TemplateOptimization): List<CodeData> =
        passes.fold(templates) { current, pass -> pass.optimizeAll(current) }

    private fun CodeData.name() = (blocks.first() as Function).data

    private fun List<TemplateElement>.json() = this.map { it.json().toString() }

    /** Checks that both programs do the same, for either way that reference parameters could work. */
    private fun assertSameBehavior(before: List<CodeData>, after: List<CodeData>, message: String = "") {
        for(alias in listOf(true, false)) {
            val expected = try {
                Interpreter(before, alias).run("main")
            } catch(_: Interpreter.OutOfSteps) {
                continue
            }
            assertEquals(expected, Interpreter(after, alias, maxSteps = 2_000_000).run("main"), message)
        }
    }

    // ---- copy elision ----

    @Test
    fun `getter reads the field straight into the return variable`() {
        val getter = template("Player.<get-name>", ret, param("<this>")) {
            val self = tempVar()
            val out = tempVar()
            set(self, localVar("<this>"))
            setVar("GetDictValue", args {
                singleton(out)
                singleton(self)
                singleton(str("name"))
            })
            set(returnVar(), out)
            control("Return", Args.create())
        }
        val expected = template("Player.<get-name>", ret, param("<this>")) {
            setVar("GetDictValue", args {
                singleton(returnVar())
                singleton(localVar("<this>"))
                singleton(str("name"))
            })
        }
        assertEquals(expected.blocks.json(), optimize(listOf(getter), CopyElision).single().blocks.json())
    }

    @Test
    fun `copies are kept when the original changes`() {
        val main = template("main") {
            val old = tempVar()
            set(localVar("x"), num(1))
            set(old, localVar("x"))
            setVar("+=", args { singleton(localVar("x")); singleton(num(1)) })
            log(old, localVar("x"))
        }
        val result = optimize(listOf(main), CopyElision)
        assertSameBehavior(listOf(main), result)
        assertEquals(listOf("1, 2"), Interpreter(result, true).run("main"))
    }

    @Test
    fun `values with text codes are not evaluated again`() {
        val main = template("main") {
            val roll = tempVar()
            set(roll, NumberItem("%random(1,6)"))
            log(roll, roll)
        }
        assertEquals(main.blocks.json(), optimize(listOf(main), CopyElision).single().blocks.json())
    }

    @Test
    fun `game values are not evaluated again`() {
        val main = template("main") {
            val health = tempVar()
            set(health, gameValue("Current Health"))
            playerAction("Damage", args { singleton(num(1)) })
            log(health)
        }
        assertEquals(main.blocks.json(), optimize(listOf(main), CopyElision).single().blocks.json())
    }

    @Test
    fun `constant locations are forwarded`() {
        val main = template("main") {
            val spawn = tempVar()
            set(spawn, loc(1.0, 2.0, 3.0))
            log(spawn)
        }
        val expected = template("main") { log(loc(1.0, 2.0, 3.0)) }
        val result = optimize(listOf(main), CopyElision)
        assertEquals(expected.blocks.json(), result.single().blocks.json())
        assertSameBehavior(listOf(main), result)
    }

    private fun CodegenCtx.getCoord(target: VarItem, location: VarItem, coordinate: String) = setVar("GetCoord", args {
        singleton(blockTag("Coordinate Type", "Plot coordinate"))
        singleton(blockTag("Coordinate", coordinate))
        singleton(target)
        singleton(location)
    })

    @Test
    fun `coordinates are read straight into the return variable`() {
        val getter = template("Location.x", ret, param("<this>")) {
            val self = tempVar()
            val out = tempVar()
            set(self, localVar("<this>"))
            getCoord(out, self, "X")
            set(returnVar(), out)
            control("Return", Args.create())
        }
        val expected = template("Location.x", ret, param("<this>")) {
            getCoord(returnVar(), localVar("<this>"), "X")
        }
        assertEquals(expected.blocks.json(), optimize(listOf(getter), CopyElision).single().blocks.json())
    }

    @Test
    fun `lists are only copied if the original is used again`() {
        fun program(useOriginal: Boolean) = template("main") {
            val copy = tempVar()
            setVar("CreateList", args { singleton(localVar("x")); plural(num(1), num(2)) })
            set(copy, localVar("x"))
            setVar("AppendValue", args { singleton(copy); plural(num(3)) })
            log(copy)
            if(useOriginal) log(localVar("x"))
        }
        for(useOriginal in listOf(true, false)) {
            val main = program(useOriginal)
            val result = optimize(listOf(main), CopyElision)
            assertSameBehavior(listOf(main), result)
            assertEquals(main.blocks.size - (if(useOriginal) 0 else 1), result.single().blocks.size)
        }
    }

    @Test
    fun `popping from a list is kept even if the value is unused`() {
        val main = template("main") {
            setVar("PopListValue", args { singleton(tempVar()); singleton(gameVar("list")); singleton(num(1)) })
        }
        assertEquals(main.blocks.json(), optimize(listOf(main), CopyElision).single().blocks.json())
    }

    /** Copies an object to `y`, makes a virtual call on the original, and then uses both. */
    private fun virtualCall(receiverType: DfType, body: CodegenCtx.() -> Unit) = listOf(
        template("main") {
            setVar("CreateDict", args { singleton(gameVar("obj")) })
            setVar("SetDictValue", args { singleton(gameVar("obj")); singleton(str("__class")); singleton(str("A")) })
            set(localVar("x"), str("obj"))
            set(localVar("y"), localVar("x"))
            callFunction("%entry(%var(local-x),__class).change", args {
                singleton("return", tempVar())
                singleton("<this>", localVar("x"))
            })
            log(localVar("x"), localVar("y"))
        },
        template("A.change", ret, ParameterItem("local-<this>", receiverType), body = body)
    )

    @Test
    fun `virtual calls can change a receiver that is passed by reference`() {
        val before = virtualCall(DfType.VARIABLE) { set(localVar("<this>"), str("changed")) }
        val after = optimize(before, CopyElision, FunctionInlining(12), CopyElision)
        assertSameBehavior(before, after)
        assertEquals("changed, obj", Interpreter(after, true).run("main").first())
    }

    @Test
    fun `virtual calls do not change a receiver that is passed by value`() {
        val before = virtualCall(DfType.ANY) { log(localVar("<this>")) }
        val after = optimize(before, CopyElision)
        assertSameBehavior(before, after)
        // The copy is gone, since the call can't make the two variables different.
        assertTrue(after[0].blocks.size < before[0].blocks.size)
    }

    private fun CodegenCtx.setField(target: VarItem, name: String, value: VarItem) =
        setVar("SetDictValue", args { singleton(target); singleton(str(name)); singleton(value) })

    private fun CodegenCtx.getField(out: VarItem, target: VarItem, name: String) =
        setVar("GetDictValue", args { singleton(out); singleton(target); singleton(str(name)) })

    private fun CodegenCtx.callMethod(name: String, self: VarItem, out: VarItem = tempVar()) =
        callFunction(name, args { singleton("return", out); singleton("<this>", self) })

    private val self = ParameterItem("local-<this>", DfType.VARIABLE)

    @Test
    fun `game values are forwarded until something could change them`() {
        val main = template("main") {
            val uuid = tempVar()
            set(uuid, gameValue("UUID"))
            setField(localVar("x"), "name", uuid)
            log(localVar("x"))
        }
        val expected = template("main") {
            setField(localVar("x"), "name", gameValue("UUID"))
            log(localVar("x"))
        }
        val result = optimize(listOf(main), CopyElision)
        assertEquals(expected.blocks.json(), result.single().blocks.json())
        assertSameBehavior(listOf(main), result)
    }

    @Test
    fun `game values are kept if they could be different later`() {
        fun assertKept(body: CodegenCtx.() -> Unit) {
            val main = template("main", body = body)
            assertEquals(main.blocks.json(), optimize(listOf(main), CopyElision).single().blocks.json())
        }
        fun CodegenCtx.use(value: VarItem) = setVar("+=", args { singleton(gameVar("x")); singleton(value) })
        assertKept { set(lineVar("a"), gameValue("Timestamp")); use(lineVar("a")) }
        assertKept {
            set(lineVar("a"), gameValue("UUID"))
            selectObject("Reset", Args.create())
            use(lineVar("a"))
        }
        assertKept { set(lineVar("a"), gameValue("UUID")); control("Wait", Args.create()); use(lineVar("a")) }
        // This would be evaluated for each selected player.
        assertKept { set(lineVar("a"), gameValue("UUID", "Selection")); log(lineVar("a")) }
    }

    @Test
    fun `block tags that can not use a value are left alone`() {
        val main = template("main") {
            set(lineVar("a"), str("X"))
            setVar("GetCoord", args {
                singleton(blockTag("Coordinate", "X", lineVar("a")))
                singleton(gameVar("x"))
                singleton(gameVar("y"))
            })
        }
        assertEquals(main.blocks.json(), optimize(listOf(main), CopyElision).single().blocks.json())
    }

    @Test
    fun `objects that are never used are removed`() {
        val main = template("main") {
            val obj = tempVar()
            setVar("CreateDict", args { singleton(obj) })
            setField(obj, "a", num(1))
            setField(obj, "b", num(2))
        }
        assertEquals(1, optimize(listOf(main), CopyElision).single().blocks.size)
    }

    @Test
    fun `objects are only copied for methods that change them`() {
        fun program(method: CodeData) = listOf(
            template("main") {
                setField(localVar("x"), "k", num(1))
                set(localVar("y"), localVar("x"))
                callMethod("A.outer", localVar("y"))
                log(localVar("x"), localVar("y"))
            },
            // Whether this changes the object depends on the function it calls.
            template("A.outer", ret, self) { callMethod("A.inner", localVar("<this>"), returnVar()) },
            method
        )
        val reading = program(template("A.inner", ret, self) { getField(returnVar(), localVar("<this>"), "k") })
        val writing = program(template("A.inner", ret, self) { setField(localVar("<this>"), "k", num(2)) })
        for([before, removed] in listOf(reading to 1, writing to 0)) {
            val after = optimize(before, CopyElision)
            assertEquals(before[0].blocks.size - removed, after[0].blocks.size)
            assertSameBehavior(before, after)
        }
    }

    @Test
    fun `methods of an object can change it while a copy is in use`() {
        val before = listOf(
            template("main") {
                setField(gameVar("object.A"), "k", num(1))
                callMethod("A.change", gameVar("object.A"))
            },
            template("A.change", ret, self) {
                set(localVar("copy"), gameVar("object.A"))
                setField(localVar("<this>"), "k", num(2))
                log(localVar("copy"))
            }
        )
        assertSameBehavior(before, optimize(before, CopyElision, FunctionInlining(12), CopyElision))
    }

    // ---- condition simplification ----

    private fun assertSimplified(expected: CodeData, before: CodeData) {
        val after = optimize(listOf(before), ConditionSimplification)
        assertEquals(expected.blocks.json(), after.single().blocks.json())
        assertSameBehavior(listOf(before), after)
    }

    private fun CodegenCtx.compare(action: String, a: VarItem, b: VarItem): VarItem {
        val out = tempVar()
        set(out, FALSE)
        ifVar(action, args { singleton(a); singleton(b) }) { set(out, TRUE) }
        return out
    }

    /** Generates a `when` the same way as the compiler. */
    private fun CodegenCtx.whenBlock(vararg branches: Pair<() -> VarItem, () -> VarItem>): VarItem {
        val out = tempVar()
        repeat("Forever", Args.create()) {
            for([condition, result] in branches) {
                ifVar("=", args { singleton(condition()); plural(TRUE) }) {
                    set(out, result())
                    control("StopRepeat", Args.create())
                }
            }
            control("StopRepeat", Args.create())
        }
        return out
    }

    private fun CodegenCtx.logBranch(value: Int): () -> VarItem = { log(num(value)); UNIT }

    @Test
    fun `known conditions are replaced with the branch that is taken`() {
        for([value, taken] in listOf(3 to 1, 4 to 2)) {
            val main = template("main") {
                set(localVar("x"), num(value))
                ifVar("=", args { singleton(localVar("x")); plural(num(5), NumberItem("3.0")) }) { log(num(1)) }
                elseBlock { log(num(2)) }
            }
            assertSimplified(template("main") { log(num(taken)) }, main)
        }
    }

    @Test
    fun `conditions that depend on the server are kept`() {
        val x = CodegenCtx().gameVar("x")
        for(value in listOf(NumberItem("%random(0,1)"), NumberItem("1.0001"), StringItem("1"), x)) {
            val main = template("main") {
                ifVar("=", args { singleton(value); singleton(num(1)) }) { log(num(1)) }
            }
            assertEquals(main.blocks.json(), optimize(listOf(main), ConditionSimplification).single().blocks.json())
        }
    }

    @Test
    fun `comparisons are used directly`() {
        assertSimplified(
            template("main") {
                ifVar(">", args { singleton(gameVar("a")); singleton(gameVar("b")) }) { log(num(1)) }
            },
            template("main") {
                val result = compare(">", gameVar("a"), gameVar("b"))
                ifVar("=", args { singleton(result); plural(TRUE) }) { log(num(1)) }
            }
        )
    }

    @Test
    fun `comparisons that are used again keep their variable`() {
        assertSimplified(
            template("main") {
                set(lineVar("t-1"), FALSE)
                ifVar(">", args { singleton(gameVar("a")); singleton(gameVar("b")) }) {
                    set(lineVar("t-1"), TRUE)
                    log(num(1))
                }
                log(lineVar("t-1"))
            },
            template("main") {
                val result = compare(">", gameVar("a"), gameVar("b"))
                ifVar("=", args { singleton(result); plural(TRUE) }) { log(num(1)) }
                log(result)
            }
        )
    }

    @Test
    fun `loop conditions are inverted`() {
        fun program(stop: CodegenCtx.() -> Unit) = template("main") {
            set(gameVar("i"), num(0))
            repeat("Forever", Args.create()) {
                stop()
                log(gameVar("i"))
                setVar("+=", args { singleton(gameVar("i")); singleton(num(1)) })
            }
        }
        assertSimplified(
            program {
                ifVar("<", args { singleton(gameVar("i")); singleton(num(3)) }, "NOT") {
                    control("StopRepeat", Args.create())
                }
            },
            program {
                val result = compare("<", gameVar("i"), num(3))
                ifVar("=", args { singleton(result); plural(FALSE) }) { control("StopRepeat", Args.create()) }
            }
        )
    }

    @Test
    fun `when with an else becomes if and else`() {
        assertSimplified(
            template("main") {
                ifVar(">", args { singleton(gameVar("a")); singleton(num(1)) }) { log(num(1)) }
                elseBlock { log(num(2)) }
            },
            template("main") {
                whenBlock({ compare(">", gameVar("a"), num(1)) } to logBranch(1), { TRUE } to logBranch(2))
            }
        )
    }

    @Test
    fun `and becomes nested ifs`() {
        assertSimplified(
            template("main") {
                ifVar(">", args { singleton(gameVar("a")); singleton(num(1)) }) {
                    ifVar("<", args { singleton(gameVar("a")); singleton(num(5)) }) { log(num(1)) }
                }
            },
            template("main") {
                val both = whenBlock(
                    { compare(">", gameVar("a"), num(1)) } to { compare("<", gameVar("a"), num(5)) },
                    { TRUE } to { FALSE }
                )
                whenBlock({ both } to logBranch(1))
            }
        )
    }

    @Test
    fun `when with many branches never gets longer`() {
        for(count in 1..8) for(value in 0..count) {
            val main = template("main") {
                set(gameVar("a"), num(value))
                whenBlock(
                    *Array(count) { idx -> { compare("=", gameVar("a"), num(idx)) } to logBranch(idx) },
                    { TRUE } to logBranch(-1)
                )
            }
            val old = optimize(listOf(main), CopyElision)
            val new = optimize(listOf(main), ConditionSimplification)
            assertTrue(new.single().blocks.size < old.single().blocks.size)
            assertSameBehavior(listOf(main), new)
        }
    }

    // ---- function inlining ----

    @Test
    fun `methods of objects in game variables are inlined`() {
        val before = listOf(
            template("main") {
                callMethod("A.increment", gameVar("object.A"))
                getField(localVar("x"), gameVar("object.A"), "k")
                log(localVar("x"))
            },
            template("A.increment", ret, self) {
                val old = tempVar()
                val new = tempVar()
                getField(old, localVar("<this>"), "k")
                setVar("+", args { singleton(new); plural(old, num(1)) })
                setField(localVar("<this>"), "k", new)
            }
        )
        val after = optimize(before, FunctionInlining(12), CopyElision)
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertSameBehavior(before, after)
        assertEquals("1", Interpreter(after, true).run("main").first())
    }

    private val double = template("double", ret, param("x")) {
        setVar("+", args { singleton(returnVar()); plural(localVar("x"), localVar("x")) })
    }

    private val doubleTwice = template("main") {
        val a = tempVar()
        val b = tempVar()
        callFunction("double", args { singleton("return", a); singleton("x", num(4)) })
        callFunction("double", args { singleton("return", b); singleton("x", a) })
        log(b)
    }

    @Test
    fun `inlining keeps the original function`() {
        val before = listOf(doubleTwice, double)
        val after = optimize(before, FunctionInlining(1), CopyElision)
        assertEquals(listOf("main", "double"), after.map { it.name() })
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertEquals(4, after[0].blocks.size)
        assertSameBehavior(before, after)
    }

    @Test
    fun `functions over the limit are not inlined`() {
        val after = optimize(listOf(doubleTwice, double), FunctionInlining(0))
        assertEquals(doubleTwice.blocks.json(), after[0].blocks.json())
    }

    @Test
    fun `recursive functions are not inlined`() {
        val recursive = template("f", ret) { callFunction("f", args { singleton("return", returnVar()) }) }
        val main = template("main") { callFunction("f", args { singleton("return", tempVar()) }) }
        assertEquals(main.blocks.json(), optimize(listOf(main, recursive), FunctionInlining(50))[0].blocks.json())
    }

    @Test
    fun `early returns do not leave the caller`() {
        val sign = template("sign", ret, param("x")) {
            ifVar("<", args { singleton(localVar("x")); singleton(num(0)) }) {
                set(returnVar(), num(-1))
                control("Return", Args.create())
            }
            set(returnVar(), num(1))
        }
        val main = template("main") {
            for(value in listOf(-5, 5)) {
                val out = tempVar()
                callFunction("sign", args { singleton("return", out); singleton("x", num(value)) })
                log(out)
            }
        }
        val after = optimize(listOf(main, sign), CopyElision, FunctionInlining(20), CopyElision)
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertSameBehavior(listOf(main, sign), after)
        assertEquals(listOf("-1", "1"), Interpreter(after, false).run("main"))
    }

    @Test
    fun `functions that change the selection are inlined`() {
        val select = template("select", ret, param("name")) {
            selectObject("PlayerName", args { singleton(localVar("name")) })
        }
        val deselect = template("deselect", ret) { selectObject("Reset", Args.create()) }
        val send = template("send", ret, param("name"), param("message")) {
            callFunction("select", args { singleton("return", tempVar()); singleton("name", localVar("name")) })
            log(localVar("message"))
            callFunction("deselect", args { singleton("return", tempVar()) })
        }
        val main = template("main") {
            callFunction("send", args {
                singleton("return", tempVar()); singleton("name", str("a")); singleton("message", num(1))
            })
            log(num(2))
            // Called while there already is a selection, which it replaces.
            callFunction("select", args { singleton("return", tempVar()); singleton("name", str("b")) })
            callFunction("send", args {
                singleton("return", tempVar()); singleton("name", str("c")); singleton("message", num(3))
            })
            log(num(4))
        }
        val before = listOf(main, send, select, deselect)
        val after = optimize(before, CopyElision, FunctionInlining(12), CopyElision)
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertSameBehavior(before, after)
        assertEquals(listOf("[a] 1", "2", "[c] 3", "4"), Interpreter(after, true).run("main"))
    }

    // ---- phantom values ----

    /** `val out = phantom(); init(out); return out`, called twice from a loop. */
    private fun phantomProgram(init: CodegenCtx.(VarItem) -> Unit) = listOf(
        template("main") {
            repeat("Multiple", args { singleton(num(2)) }) {
                val out = tempVar()
                callFunction("create", args { singleton("return", out); singleton("x", num(3)) })
                log(out)
            }
        },
        template("create", ret, param("x")) {
            set(localVar("out"), PhantomItem)
            init(localVar("out"))
            set(returnVar(), localVar("out"))
            control("Return", Args.create())
        }
    )

    @Test
    fun `functions with phantom values and trailing returns are inlined`() {
        val before = phantomProgram { out -> setVar("+", args { singleton(out); plural(localVar("x"), num(1)) }) }
        val inlined = optimize(before, FunctionInlining(3))
        assertTrue(inlined[0].blocks.none { it is CallFunction })
        assertSameBehavior(before, inlined)

        val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
        assertEquals(listOf("main"), after.map { it.name() })
        assertTrue("phantom" !in after[0].blocks.json().toString())
        assertSameBehavior(before, after)
    }

    @Test
    fun `phantom values are removed if a block initializes them by reference`() {
        val before = phantomProgram { out -> playerAction("GetItemCooldown", args { singleton(out); singleton(str("stone")) }) }
        val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
        assertEquals(listOf("main"), after.map { it.name() })
        // The function, the loop with its brackets, and the two actions.
        assertEquals(6, after[0].blocks.size)
        assertTrue("phantom" !in after[0].blocks.json().toString())
    }

    @Test
    fun `phantom values that are used do not keep values from previous iterations`() {
        val inits = listOf<CodegenCtx.(VarItem) -> Unit>(
            { out -> setVar("+", args { singleton(out); plural(out, localVar("x")) }) },
            { out -> setVar("+=", args { singleton(out); plural(localVar("x")) }) }
        )
        for(init in inits) {
            val before = phantomProgram(init)
            val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
            assertEquals(listOf("main"), after.map { it.name() })
            assertSameBehavior(before, after)
            assertEquals(listOf("3", "3"), Interpreter(after, true).run("main"))
        }
    }

    // ---- dead function elimination ----

    private fun caller(name: String, vararg callees: String) = template(name) {
        callees.forEach { callFunction(it, Args.create()) }
    }

    private fun liveNames(templates: List<CodeData>, vararg entryPoints: String): List<String> =
        optimize(templates, DeadFunctionElimination(entryPoints.toSet())).map { it.name() }

    @Test
    fun `only functions reachable from an entry point are kept`() {
        val templates = listOf(
            caller("unused", "b"), caller("b"), caller("a", "b", "a"), caller("main", "a", "not.in.this.module"),
            caller("cycle1", "cycle2"), caller("cycle2", "cycle1")
        )
        assertEquals(listOf("b", "a", "main"), liveNames(templates, "main"))
    }

    @Test
    fun `functions that were inlined everywhere are removed`() {
        val before = listOf(doubleTwice, double)
        val after = optimize(before, FunctionInlining(1), CopyElision, DeadFunctionElimination(setOf("main")))
        assertEquals(listOf("main"), after.map { it.name() })
        assertSameBehavior(before, after)
    }

    @Test
    fun `virtual calls keep every implementation`() {
        val templates = listOf(
            caller("main", "%entry(%var(t-1),__class).speak"),
            caller("Cat.speak", "Cat.meow"), caller("pets.Dog.speak"), caller("Cat.meow"),
            caller("Cat.speaker"), caller("Cat.unspeak"), caller("Cat.speak.<init>")
        )
        assertEquals(listOf("main", "Cat.speak", "pets.Dog.speak", "Cat.meow"), liveNames(templates, "main"))
    }

    @Test
    fun `all overloads are kept`() {
        val templates = listOf(caller("main", "f"), caller("f"), template("f", param("x")) {})
        assertEquals(listOf("main", "f", "f"), liveNames(templates, "main"))
    }

    @Test
    fun `processes are kept if they are started`() {
        fun process(name: String) = CodeData(listOf(Process(name, listOf())))
        val main = template("main") { startProcess("used", Args.create()) }
        val used = process("used")
        val after = optimize(
            listOf(main, used, process("unused"), caller("used")), DeadFunctionElimination(setOf("main"))
        )
        assertEquals(listOf(main, used), after)
    }

    @Test
    fun `events are entry points`() {
        val event = CodeData(listOf(GameEvent("PlotStartup"), CallFunction("a", Args.create())))
        val used = caller("a")
        assertEquals(listOf(event, used), optimize(listOf(event, used, caller("b")), DeadFunctionElimination(setOf())))
    }

    @Test
    fun `libraries without an entry point are kept whole`() {
        assertEquals(listOf("a", "b"), liveNames(listOf(caller("a", "b"), caller("b"))))
    }

    // ---- template splitting ----

    private fun assertFits(templates: List<CodeData>, maxLength: Int, message: String = "") {
        for(template in templates) {
            val length = template.blocks.size * TemplateSplitting.ELEMENT_LENGTH
            assertTrue(length <= maxLength, "${template.name()} is $length long. $message")
        }
    }

    @Test
    fun `templates that fit are not split`() {
        val main = template("main") { repeat(149) { log(num(it)) } }
        assertEquals(listOf(main), TemplateSplitting(300).optimize(main, listOf(main)))
    }

    @Test
    fun `long templates are split into as few parts as possible`() {
        val main = template("main") { repeat(299) { log(num(it)) } }
        val after = TemplateSplitting(350).optimize(main, listOf(main))
        assertEquals(2, after.size)
        assertFits(after, 350)
        assertTrue(after[0].blocks.size - after[1].blocks.size in -2..2)
        assertSameBehavior(listOf(main), after)
    }

    @Test
    fun `a loop that is too long has its contents moved`() {
        val main = template("main") {
            repeat("Forever", Args.create()) {
                setVar("+=", args { singleton(localVar("i")); singleton(num(1)) })
                repeat(120) { idx ->
                    log(localVar("i"), num(idx))
                    ifVar("=", args { singleton(localVar("i")); singleton(num(idx + 3)) }) {
                        control(if(idx % 2 == 0) "Skip" else "StopRepeat", Args.create())
                    }
                }
                ifVar("=", args { singleton(localVar("i")); singleton(num(9)) }) {
                    control("Return", Args.create())
                }
            }
            log(str("done"))
        }
        val after = TemplateSplitting(100).optimize(main, listOf(main))
        assertFits(after, 100)
        assertSameBehavior(listOf(main), after)
    }

    @Test
    fun `selections stay in one template`() {
        val main = template("main") {
            repeat(30) {
                selectObject("PlayerName", args { singleton(str("Endistic")) })
                log(num(it))
                selectObject("Reset", Args.create())
            }
        }
        val after = TemplateSplitting(60).optimize(main, listOf(main))
        assertFits(after, 60)
        for(template in after) {
            assertEquals(0, template.blocks.count { it is SelectObject } % 2, template.name())
        }
    }

    @Test
    fun `more variables than a function can take`() {
        val main = template("main") {
            repeat(80) { set(localVar("v$it"), num(it)) }
            repeat(80) { log(localVar("v$it")) }
        }
        val after = TemplateSplitting(200).optimize(main, listOf(main))
        assertFits(after, 200)
        for(template in after) assertTrue((template.blocks.first() as Function).args.size <= 25)
        assertSameBehavior(listOf(main), after)
    }

    @Test
    fun `limits without space for any code are rejected`() {
        assertFailsWith<IllegalArgumentException> { TemplateSplitting(10) }
    }

    // ---- random programs ----

    private inner class ProgramGenerator(private val random: Random) {
        fun generate(size: Int): List<CodeData> {
            val functions = mutableListOf<CodeData>()
            for(idx in 0..3) {
                functions.add(template(
                    "f$idx", ret, ParameterItem("local-this", DfType.VARIABLE), param("a"), param("b")
                ) {
                    set(returnVar(), num(idx))
                    statements(random.nextInt(1, 3 + idx * 3), idx, 0, false)
                    if(random.nextBoolean()) {
                        set(returnVar(), value())
                        control("Return", Args.create())
                    }
                })
            }
            functions.add(template("main") {
                statements(size, 4, 0, false)
                for(name in names) log(lineVar(name))
            })
            return functions.shuffled(random)
        }

        private val names = listOf("t-1", "t-2", "t-3", "t-4", "local-a", "local-b", "local-x", "local-y")

        private fun CodegenCtx.variable(): VarItem = when(random.nextInt(12)) {
            0 -> gameVar("g")
            1 -> gameVar("obj%var(${names.random(random)})")
            else -> lineVar(names.random(random))
        }

        private fun CodegenCtx.value(): VarItem = when(random.nextInt(9)) {
            8 -> gameValue("Location")
            0, 1 -> num(random.nextInt(4))
            2 -> StringItem("<%var(${names.random(random)})>")
            3 -> str("s")
            else -> variable()
        }

        private fun CodegenCtx.statements(count: Int, callable: Int, depth: Int, inLoop: Boolean) {
            repeat(count) { statement(callable, depth, inLoop) }
        }

        private fun CodegenCtx.statement(callable: Int, depth: Int, inLoop: Boolean) {
            when(random.nextInt(29)) {
                in 0..5 -> set(variable(), value())
                6, 7 -> setVar(listOf("+", "-", "x").random(random), args { singleton(variable()); plural(value(), value()) })
                8 -> setVar("+=", args { singleton(variable()); singleton(num(1)) })
                9 -> setVar("String", args { singleton(variable()); plural(value(), value()) })
                10 -> setVar("SetDictValue", args { singleton(variable()); singleton(str("k")); singleton(num(2)) })
                11 -> setVar("GetDictValue", args { singleton(variable()); singleton(variable()); singleton(str("k")) })
                12 -> log(value(), value())
                13, 14 -> if(callable > 0) {
                    val [out, self] = names.shuffled(random)
                    callFunction("f${random.nextInt(callable)}", args {
                        singleton("return", lineVar(out))
                        singleton("local-this", if(random.nextInt(4) == 0) gameVar("g") else lineVar(self))
                        singleton("a", value())
                        singleton("b", value())
                    })
                }
                15, 16 -> if(depth < 4) {
                    ifVar(listOf("=", "<", ">=").random(random), args { singleton(value()); singleton(value()) }) {
                        statements(random.nextInt(0, 5), callable, depth + 1, inLoop)
                    }
                    if(random.nextBoolean()) elseBlock {
                        statements(random.nextInt(0, 5), callable, depth + 1, inLoop)
                    }
                }
                17 -> if(depth < 4) {
                    val counter = lineVar("local-i$depth")
                    set(counter, num(0))
                    repeat("Forever", Args.create()) {
                        setVar("+=", args { singleton(counter); singleton(num(1)) })
                        ifVar(">", args { singleton(counter); singleton(num(3)) }) { control("StopRepeat", Args.create()) }
                        statements(random.nextInt(1, 8), callable, depth + 1, true)
                    }
                }
                18 -> if(inLoop) control(listOf("StopRepeat", "Skip").random(random), Args.create())
                20 -> setVar("SetAllCoords", args { singleton(variable()); plural(*Array(5) { value() }) })
                21 -> getCoord(variable(), variable(), listOf("X", "Y", "Z").random(random))
                22 -> setVar("CreateList", args { singleton(variable()); plural(value(), value()) })
                23 -> setVar("AppendValue", args { singleton(variable()); plural(value()) })
                24 -> selectObject("PlayerName", args { singleton(value()) })
                25 -> selectObject("Reset", Args.create())
                26 -> if(depth < 4) {
                    // A condition that is stored in a variable and then used.
                    val result = lineVar(names.random(random))
                    set(result, num(random.nextInt(2)))
                    ifVar("<", args { singleton(value()); singleton(value()) }) { set(result, num(random.nextInt(2))) }
                    ifVar("=", args { singleton(result); singleton(num(random.nextInt(2))) }) {
                        statements(random.nextInt(0, 3), callable, depth + 1, inLoop)
                    }
                    if(random.nextBoolean()) elseBlock { statements(1, callable, depth + 1, inLoop) }
                }
                27, 28 -> if(depth < 4) {
                    // Only stops are used in here, since a skip could make the loop go on forever.
                    repeat("Forever", Args.create()) {
                        repeat(random.nextInt(1, 5)) {
                            if(random.nextBoolean()) statements(1, callable, depth + 1, false)
                            ifVar("=", args { singleton(value()); singleton(value()) }) {
                                statements(random.nextInt(0, 3), callable, depth + 1, false)
                                if(random.nextInt(4) > 0) control("StopRepeat", Args.create())
                            }
                            if(random.nextInt(3) == 0) elseBlock {
                                statements(1, callable, depth + 1, false)
                                if(random.nextBoolean()) control("StopRepeat", Args.create())
                            }
                        }
                        control("StopRepeat", Args.create())
                    }
                }
                19 -> if(depth > 0 && random.nextInt(3) == 0) control("Return", Args.create())
            }
        }
    }

    /** Every seed is independent, so they are spread over half of the available cores. */
    private fun forEachSeed(count: Int, test: (Int) -> Unit) {
        val pool = Executors.newFixedThreadPool(maxOf(1, Runtime.getRuntime().availableProcessors() / 2))
        try {
            val results = List(count) { seed -> pool.submit { test(seed) } }
            try {
                results.forEach { it.get() }
            } catch(e: ExecutionException) {
                throw e.cause ?: e
            }
        } finally {
            pool.shutdownNow()
        }
    }

    @Test
    fun `random programs behave the same after optimizing`() {
        forEachSeed(1000) { seed ->
            val random = Random(seed)
            val before = ProgramGenerator(random).generate(random.nextInt(5, 80))
            val inlining = FunctionInlining(random.nextInt(0, 60))
            val deadFunctions = DeadFunctionElimination(setOf("main"))
            val maxLength = random.nextInt(60, 200)
            val splitting = TemplateSplitting(maxLength)

            assertSameBehavior(before, optimize(before, CopyElision), "copy elision, seed $seed")
            assertSameBehavior(before, optimize(before, ConditionSimplification), "conditions, seed $seed")
            assertSameBehavior(before, optimize(before, inlining), "inlining, seed $seed")
            val split = optimize(before, splitting)
            assertFits(split, maxLength, "seed $seed")
            assertSameBehavior(before, split, "splitting, seed $seed")
            assertSameBehavior(before, optimize(before, deadFunctions), "dead functions, seed $seed")
            val all = optimize(
                before, ConditionSimplification, inlining, ConditionSimplification, deadFunctions, splitting
            )
            assertFits(all, maxLength, "seed $seed")
            assertSameBehavior(before, all, "all, seed $seed")
        }
    }

    /** There are always more variables in use than a function can take, so code has to be moved out of the middle. */
    @Test
    fun `random programs with many variables behave the same after splitting`() {
        forEachSeed(300) { seed ->
            val random = Random(seed)
            val before = ProgramGenerator(random).generate(random.nextInt(50, 150)).map { data ->
                if(data.name() != "main") data else template("main") {
                    repeat(40) { set(localVar("v$it"), num(it)) }
                    data.blocks.drop(1).forEach { emit(it) }
                    repeat(40) { log(localVar("v$it")) }
                }
            }
            val maxLength = random.nextInt(100, 200)
            val after = optimize(before, TemplateSplitting(maxLength))
            assertFits(after, maxLength, "seed $seed")
            assertSameBehavior(before, after, "seed $seed")
        }
    }
}
