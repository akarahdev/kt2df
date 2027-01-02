package dev.akarah.kt2df.compiler.optimizations

import dev.akarah.kt2df.compiler.codetemplate.CodeData
import dev.akarah.kt2df.compiler.codetemplate.block.Bracket
import dev.akarah.kt2df.compiler.codetemplate.block.CallFunction
import dev.akarah.kt2df.compiler.codetemplate.block.Function
import dev.akarah.kt2df.compiler.codetemplate.block.GameEvent
import dev.akarah.kt2df.compiler.codetemplate.block.IfVariable
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerAction
import dev.akarah.kt2df.compiler.codetemplate.block.PlayerEvent
import dev.akarah.kt2df.compiler.codetemplate.block.Process
import dev.akarah.kt2df.compiler.codetemplate.block.Repeat
import dev.akarah.kt2df.compiler.codetemplate.block.SelectObject
import dev.akarah.kt2df.compiler.codetemplate.block.TemplateElement
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.Args
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.ArgsSlot
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.DfType
import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
import dev.akarah.kt2df.compiler.codetemplate.varitem.values.BucketVariableItem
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
import dev.akarah.kt2df.compiler.compiler.optimizations.ExistenceChecks
import dev.akarah.kt2df.compiler.compiler.optimizations.FunctionInlining
import dev.akarah.kt2df.compiler.compiler.optimizations.PhantomElimination
import dev.akarah.kt2df.compiler.compiler.optimizations.ObjectFlattening
import dev.akarah.kt2df.compiler.compiler.optimizations.NativeLoops
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateOptimization
import dev.akarah.kt2df.compiler.compiler.optimizations.SelectionMerging
import dev.akarah.kt2df.compiler.compiler.optimizations.TemplateSplitting
import dev.akarah.kt2df.compiler.compiler.optimizations.TextCodePromotion
import dev.akarah.kt2df.compiler.compiler.optimizations.UntilStable
import dev.akarah.kt2df.compiler.compiler.optimizations.VirtualCallResolution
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

    private fun bucket(name: String, id: String) =
        BucketVariableItem(name, id, BucketVariableItem.Namespace.Default)

    @Test
    fun `variables named by a bucket variable are kept`() {
        val main = template("main") {
            val key = tempVar()
            set(key, str("coins"))
            val id = tempVar()
            set(id, str("meow"))
            set(bucket("%var(${key.data})", "%var(${id.data})"), num(10))
            log(bucket("coins", "meow"))
        }
        for(pass in listOf(CopyElision, TextCodePromotion(convertArithmetic = true))) {
            val result = optimize(listOf(main), pass)
            assertSameBehavior(listOf(main), result)
            assertEquals("10", Interpreter(result, true).run("main").first())
        }
    }

    @Test
    fun `inlining renames the variables named by a bucket variable`() {
        val setter = template("set", ret, param("key")) {
            set(bucket("%var(local-key)", "meow"), num(10))
        }
        val main = template("main") {
            callFunction("set", args { singleton("return", tempVar()); singleton("key", str("coins")) })
            log(bucket("coins", "meow"))
        }
        val before = listOf(main, setter)
        val result = optimize(before, FunctionInlining(60))
        assertSameBehavior(before, result)
        assertEquals("10", Interpreter(result, true).run("main").first())
    }

    @Test
    fun `copies of a bucket variable are kept when it changes`() {
        val main = template("main") {
            val old = tempVar()
            set(bucket("coins", "meow"), num(1))
            set(old, bucket("coins", "meow"))
            set(bucket("coins", "meow"), num(2))
            log(old)
        }
        val result = optimize(listOf(main), CopyElision)
        assertSameBehavior(listOf(main), result)
        assertEquals("1", Interpreter(result, true).run("main").first())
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
        val after = optimize(before, CopyElision, UntilStable(FunctionInlining(12), CopyElision))
        // The last call to send is made while b is selected. Its arguments would be lost if b is offline.
        assertEquals(listOf("send"), after[0].blocks.filterIsInstance<CallFunction>().map { it.data })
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

    @Test
    fun `returns are kept if the call is the last thing in the caller`() {
        val f = template("f", ret, param("x")) {
            repeat("Forever", Args.create()) {
                repeat("Forever", Args.create()) {
                    log(localVar("x"))
                    control("Return", Args.create())
                }
                log(num(9))
            }
        }
        val before = listOf(template("main") {
            callFunction("f", args { singleton("return", tempVar()); singleton("x", num(1)) })
        }, f)
        val after = optimize(before, FunctionInlining(20))
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertSameBehavior(before, after)
    }

    @Test
    fun `calls in loops are inlined first if there is not enough space`() {
        val main = template("main") {
            callFunction("double", args { singleton("return", tempVar()); singleton("x", num(4)) })
            repeat("Multiple", args { singleton(num(2)) }) {
                callFunction("double", args { singleton("return", tempVar()); singleton("x", num(4)) })
            }
        }
        val after = optimize(listOf(main, double), FunctionInlining(20, maxTemplateBlocks = main.blocks.size + 1))[0].blocks
        assertEquals(1, after.count { it is CallFunction })
        assertTrue(after.indexOfFirst { it is CallFunction } < after.indexOfFirst { it is Repeat })
    }

    // ---- objects and virtual calls ----

    private fun CodegenCtx.create(target: VarItem, clazz: String) {
        setVar("CreateDict", args { singleton(target) })
        setField(target, "__class", str(clazz))
    }

    private fun CodegenCtx.callVirtual(method: String, self: String, out: VarItem = tempVar()) =
        callMethod("%entry($self,__class).$method", lineVar(self), out)

    private fun getter(name: String, value: Int) = template(name, ret, self) { set(returnVar(), num(value)) }

    private fun List<CodeData>.calls() = single { it.name() == "main" }.blocks.filterIsInstance<CallFunction>().map { it.data }

    @Test
    fun `virtual calls are resolved if the class is known`() {
        fun program(body: CodegenCtx.() -> Unit) = listOf(template("main") { body() }, getter("A.get", 1), getter("B.get", 2))
        fun resolved(body: CodegenCtx.() -> Unit): List<String> {
            val before = program(body)
            val after = optimize(before, VirtualCallResolution)
            assertSameBehavior(before, after)
            return after.calls()
        }

        assertEquals(listOf("A.get"), resolved {
            create(lineVar("a"), "A")
            setField(lineVar("a"), "k", num(1))
            callVirtual("get", "a", localVar("x"))
            log(localVar("x"))
        })
        // The object of a field, as long as it always has the same class.
        assertEquals(listOf("B.get"), resolved {
            create(lineVar("b"), "B")
            setField(gameVar("object.X"), "field", lineVar("b"))
            getField(lineVar("c"), gameVar("object.X"), "field")
            callVirtual("get", "c", localVar("x"))
            log(localVar("x"))
        })
        assertEquals(listOf("%entry(a,__class).get"), resolved {
            create(lineVar("a"), "A")
            ifVar(">", args { singleton(gameVar("g")); singleton(num(0)) }) { create(lineVar("a"), "B") }
            callVirtual("get", "a", localVar("x"))
            log(localVar("x"))
        })
    }

    @Test
    fun `virtual calls with a signature are resolved if there is only one method`() {
        val before = listOf(
            template("main", ParameterItem("a", DfType.ANY)) { callVirtual("get(kotlin.Int)", "a") },
            getter("pets.A.get(kotlin.Int)", 1),
            getter("pets.B.get(kotlin.String)", 2),
            getter("pets.B.other(kotlin.Int)", 3)
        )
        assertEquals(listOf("pets.A.get(kotlin.Int)"), optimize(before, VirtualCallResolution).calls())
    }

    @Test
    fun `virtual calls are resolved if there is only one method`() {
        val before = listOf(
            template("main", ParameterItem("a", DfType.ANY)) { callVirtual("get", "a") },
            getter("A.get", 1)
        )
        assertEquals(listOf("A.get"), optimize(before, VirtualCallResolution).calls())
    }

    @Test
    fun `objects that are only used locally become variables`() {
        val before = listOf(template("main") {
            repeat("Multiple", args { singleton(num(2)) }) {
                create(lineVar("a"), "A")
                // This is not set yet, even in the second iteration.
                getField(localVar("x"), lineVar("a"), "k")
                log(localVar("x"))
                setField(lineVar("a"), "k", num(5))
                getField(localVar("y"), lineVar("a"), "k")
                log(localVar("y"))
            }
        })
        val after = optimize(before, ObjectFlattening, CopyElision)
        assertSameBehavior(before, after)
        // The function, the loop with its brackets, and the two actions.
        assertEquals(6, after[0].blocks.size)
    }

    @Test
    fun `objects that are used as a whole are kept`() {
        val before = listOf(template("main") {
            create(lineVar("a"), "A")
            setField(lineVar("a"), "k", num(5))
            log(lineVar("a"))
        })
        assertEquals(before[0].blocks.json(), optimize(before, ObjectFlattening)[0].blocks.json())
    }

    // ---- native loops ----

    private fun counting(
        limit: VarItem, compare: String = "<=", step: Int = 1, after: CodegenCtx.() -> Unit = {}, body: CodegenCtx.() -> Unit
    ) = template("main") {
        set(lineVar("n"), gameValue("Location"))
        set(localVar("i"), num(1))
        repeat("Forever", Args.create()) {
            ifVar(compare, args { singleton(localVar("i")); singleton(limit) }, "NOT") { control("StopRepeat", Args.create()) }
            body()
            setVar("+", args { singleton(localVar("i")); plural(localVar("i"), num(step)) })
            after()
        }
    }

    private fun isRange(program: CodeData): Boolean {
        val after = optimize(listOf(program), NativeLoops)
        assertSameBehavior(listOf(program), after)
        return after[0].blocks.any { it is Repeat && it.action == " Range " }
    }

    @Test
    fun `loops that count up become ranges`() {
        for(limit in listOf(-1, 0, 1, 5)) for(compare in listOf("<", "<=")) for(step in 1..3) {
            assertTrue(isRange(counting(NumberItem("$limit"), compare, step) { log(lineVar("local-i")) }))
        }
        assertTrue(isRange(counting(lineVariable("n")) { log(lineVar("local-i")) }))
    }

    @Test
    fun `loops that use the counter in other ways are kept`() {
        val limit = NumberItem("5")
        assertTrue(!isRange(counting(limit, after = { log(localVar("i")) }) {}))
        assertTrue(!isRange(counting(limit) { setVar("+=", args { singleton(localVar("i")) }) }))
        assertTrue(!isRange(counting(lineVariable("n")) { set(lineVar("n"), num(2)) }))
        assertTrue(!isRange(counting(lineVariable("n"), "<") { log(localVar("i")) }))
        val usedAfter = counting(limit) { log(num(1)) }
        assertTrue(!isRange(template("main") {
            usedAfter.blocks.drop(1).forEach { emit(it) }
            log(localVar("i"))
        }))
    }

    private fun lineVariable(name: String) = CodegenCtx().lineVar(name)

    @Test
    fun `loops that start with a condition check it themselves`() {
        val before = listOf(template("main") {
            set(lineVar("a"), num(0))
            setVar("+", args { singleton(lineVar("t")); plural(lineVar("a"), num(1)) })
            repeat("Forever", Args.create()) {
                ifVar(">", args { singleton(lineVar("t")); singleton(num(20)) }) { control("StopRepeat", Args.create()) }
                log(lineVar("t"))
                setVar("x", args { singleton(lineVar("t")); plural(lineVar("t"), num(2)) })
                ifVar("=", args { singleton(lineVar("t")); singleton(num(4)) }) { control("Skip", Args.create()) }
                log(lineVar("a"))
            }
        })
        // The first value of t can't be moved into the condition, even though nothing else uses it.
        val after = optimize(before, NativeLoops, TextCodePromotion())
        val loop = after[0].blocks.filterIsInstance<Repeat>().single()
        assertEquals(listOf("While", ">", "NOT"), listOf(loop.action, loop.subAction, loop.attribute))
        assertSameBehavior(before, after)
    }

    @Test
    fun `first values are not moved into the condition of a loop`() {
        val before = listOf(template("main") {
            setVar("+", args { singleton(lineVar("t")); plural(lineVar("a"), num(1)) })
            repeat("Forever", Args.create()) {
                ifVar(">", args { singleton(lineVar("t")); singleton(num(3)) }) { control("StopRepeat", Args.create()) }
                setVar("+", args { singleton(lineVar("b")); plural(lineVar("b"), num(1)) })
                setVar("x", args { singleton(lineVar("t")); plural(lineVar("b"), num(2)) })
            }
            log(lineVar("b"))
        })
        assertSameBehavior(before, optimize(before, NativeLoops, TextCodePromotion()))
    }

    @Test
    fun `handlers are inlined into their event`() {
        val handler = template("handler", ret, param("event")) {
            ifVar("=", args { singleton(gameVar("a")); singleton(num(0)) }) {
                setVar("+=", args { singleton(gameVar("a")) })
                control("Return", Args.create())
            }
            log(num(1))
        }
        val event = CodeData(listOf(GameEvent("main")) + List(2) {
            CallFunction("handler", args { singleton("return", lineVariable("_")); singleton("event", NumberItem("0")) })
        })
        val before = listOf(event, handler)
        val after = optimize(before, *TemplateOptimization.pipeline(setOf()).toTypedArray())
        assertEquals(1, after.size)
        assertTrue(after[0].blocks.none { it is CallFunction })
        assertSameBehavior(before, after)
        val reversed = optimize(listOf(CodeData(event.blocks.dropLast(1)), handler), FunctionInlining(20))
        assertSameBehavior(listOf(CodeData(event.blocks.dropLast(1)), handler), reversed)
    }

    /** `for(i in 1..10) log(i)`, the way it's generated for an iterator. */
    @Test
    fun `iterators become native loops`() {
        val before = listOf(
            template("main") {
                create(lineVar("it"), "Iterator")
                setField(lineVar("it"), "idx", num(1))
                setField(lineVar("it"), "to", num(10))
                repeat("Forever", Args.create()) {
                    val hasNext = tempVar()
                    val next = tempVar()
                    callVirtual("hasNext", "it", hasNext)
                    ifVar("=", args { singleton(hasNext); plural(FALSE) }) { control("StopRepeat", Args.create()) }
                    callVirtual("next", "it", next)
                    set(localVar("i"), next)
                    log(localVar("i"))
                }
            },
            template("Iterator.hasNext", ret, self) {
                getField(tempVar(), localVar("<this>"), "idx")
                getField(tempVar(), localVar("<this>"), "to")
                set(returnVar(), num(0))
                ifVar("<=", args { singleton(lineVar("t-1")); singleton(lineVar("t-2")) }) { set(returnVar(), num(1)) }
            },
            template("Iterator.next", ret, self) {
                getField(returnVar(), localVar("<this>"), "idx")
                setVar("+", args { singleton(lineVar("t-1")); plural(returnVar(), num(1)) })
                setField(localVar("<this>"), "idx", lineVar("t-1"))
            }
        )
        val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
        assertSameBehavior(before, after)
        // The function, the loop with its brackets, and the action.
        assertEquals(5, after.single().blocks.size)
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

    // ---- text code promotion ----

    private fun CodegenCtx.binary(action: String, target: VarItem, vararg values: VarItem) =
        setVar(action, args { singleton(target); plural(*values) })

    private fun CodegenCtx.get(action: String, target: VarItem, source: VarItem, key: VarItem) =
        setVar(action, args { singleton(target); singleton(source); singleton(key) })

    private fun assertPromoted(expected: CodeData, before: CodeData) {
        val after = optimize(listOf(before), TextCodePromotion())
        assertEquals(expected.blocks.json(), after.single().blocks.json())
    }

    private fun assertNotPromoted(before: CodeData) = assertPromoted(before, before)

    @Test
    fun `arithmetic on fields becomes a single number`() {
        val before = template("main", param("p"), param("a")) {
            get("GetDictValue", lineVar("t-1"), localVar("p"), str("x"))
            binary("+", lineVar("t-2"), lineVar("t-1"), num(1))
            binary("x", lineVar("t-3"), lineVar("t-2"), localVar("a"))
            log(lineVar("t-3"))
        }
        assertPromoted(template("main", param("p"), param("a")) {
            log(num("%math(%math(%entry(local-p,x)+1)*%var(local-a))"))
        }, before)
    }

    @Test
    fun `promoted programs calculate the same`() {
        val main = template("main") {
            setVar("CreateList", args { singleton(localVar("list")); plural(num(7), num(-3)) })
            set(localVar("i"), num(1))
            binary("+", tempVar(), localVar("i"), num(1))
            get("GetListValue", lineVar("t-2"), localVar("list"), lineVar("t-1"))
            get("GetListValue", lineVar("t-3"), localVar("list"), localVar("i"))
            binary("-", lineVar("t-4"), lineVar("t-3"), lineVar("t-2"), num(2))
            binary("/", lineVar("t-5"), lineVar("t-4"), num(4))
            ifVar(">", args { singleton(lineVar("t-5")); singleton(num(1)) }) { log(str("yes")) }
            binary("+", localVar("i"), localVar("i"), num(1))
            binary("x", localVar("i"), localVar("i"), num(3))
            binary("String", lineVar("t-6"), str("i="), localVar("i"), str("!"))
            log(lineVar("t-6"))
        }
        val after = optimize(listOf(main), TextCodePromotion())
        assertSameBehavior(listOf(main), after)
        assertEquals(listOf("yes", "i=6!"), Interpreter(after, true).run("main"))
        assertTrue(StringItem("i=%var(local-i)!") in after.single().blocks.flatMap { block ->
            (block as? PlayerAction)?.args?.let { args ->
                args.keys().flatMap { (args.lookup(it) as? ArgsSlot.Plural)?.values.orEmpty() }
            }.orEmpty()
        })
    }

    @Test
    fun `blocks are not promoted if their result or inputs matter elsewhere`() {
        // Used more often than it's worth
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            repeat(4) { log(lineVar("t")) }
        })
        // Changes before the second use
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            log(lineVar("t"))
            set(localVar("a"), num(5))
            log(lineVar("t"), localVar("a"))
        })
        // Used after the branch as well, or only sometimes set by this block
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            ifVar("=", args { singleton(localVar("a")); singleton(num(1)) }) { set(lineVar("t"), num(2)) }
            log(lineVar("t"))
        })
        assertNotPromoted(template("main", param("a")) {
            ifVar("=", args { singleton(localVar("a")); singleton(num(1)) }) {
                binary("+", lineVar("t"), localVar("a"), num(1))
            }
            log(lineVar("t"))
        })
        // An input changes in between
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            set(localVar("a"), num(5))
            log(lineVar("t"), localVar("a"))
        })
        // Would be calculated once per iteration
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            repeat("Forever", Args.create()) { log(lineVar("t")) }
        })
    }

    @Test
    fun `blocks without an equivalent text code are kept`() {
        // Could be a list or an item
        assertNotPromoted(template("main", param("d")) {
            get("GetDictValue", lineVar("t"), localVar("d"), str("k"))
            log(lineVar("t"))
        })
        // The key would end the text code
        assertNotPromoted(template("main", param("d")) {
            get("GetDictValue", lineVar("t"), localVar("d"), str("a,b)"))
            binary("+", localVar("x"), lineVar("t"), num(1))
        })
        // Rounds down, unlike %round
        assertNotPromoted(template("main", param("a")) {
            setVar("/", args {
                singleton(blockTag("Division Mode", "Floor result")); singleton(lineVar("t")); plural(localVar("a"), num(2))
            })
            log(lineVar("t"))
        })
        // Line variables would be picked over a game variable
        assertNotPromoted(template("main") {
            binary("+", lineVar("t"), gameVar("g"), num(1))
            log(lineVar("t"))
        })
        // Arithmetic doesn't work in strings
        assertNotPromoted(template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            log(str("<%var(t)>"))
        })
        // Could be a styled text
        assertNotPromoted(template("main", param("a")) {
            binary("String", lineVar("t"), str("hi "), localVar("a"))
            log(lineVar("t"))
        })
    }

    @Test
    fun `results are calculated again if that is faster`() {
        val sum = "%math(%var(local-a)+1)"
        assertPromoted(template("main", param("a")) {
            log(num(sum), num(sum))
        }, template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            log(lineVar("t"), lineVar("t"))
        })
        // Only one of the branches needs it at all.
        assertPromoted(template("main", param("a")) {
            ifVar("=", args { singleton(localVar("a")); singleton(num(1)) }) { log(num(sum)) }
            elseBlock { log(num(2)) }
        }, template("main", param("a")) {
            binary("+", lineVar("t"), localVar("a"), num(1))
            ifVar("=", args { singleton(localVar("a")); singleton(num(1)) }) { log(lineVar("t")) }
            elseBlock { log(num(2)) }
        })
        // Fields can be read twice, but not three times.
        fun reads(count: Int) = template("main", param("d")) {
            get("GetDictValue", lineVar("t"), localVar("d"), str("k"))
            repeat(count) { setVar("+=", args { singleton(localVar("x")); singleton(lineVar("t")) }) }
            log(localVar("x"))
        }
        assertPromoted(template("main", param("d")) {
            repeat(2) { setVar("+=", args { singleton(localVar("x")); singleton(num("%entry(local-d,k)")) }) }
            log(localVar("x"))
        }, reads(2))
        assertNotPromoted(reads(3))
    }

    @Test
    fun `fields that only hold plain values are used in text`() {
        fun program(value: VarItem) = listOf(template("main", param("d")) {
            get("GetDictValue", lineVar("t"), localVar("d"), str("name"))
            binary("String", lineVar("u"), str("Hi "), lineVar("t"))
            log(lineVar("u"))
        }, template("other") { setField(gameVar("o"), "name", value) })

        val game = CodegenCtx().gameVar("g")
        fun promoted(value: VarItem) = optimize(program(value), TextCodePromotion())[0].blocks
        assertEquals(template("main", param("d")) { log(str("Hi %entry(local-d,name)")) }.blocks.json(), promoted(StringItem("x")).json())
        assertEquals(program(game)[0].blocks.json(), promoted(game).json())
    }

    @Test
    fun `arithmetic that is left over uses text codes`() {
        val convert = TextCodePromotion(convertArithmetic = true)
        val before = template("main", param("a")) {
            binary("+", gameVar("g"), localVar("a"), num(1))
            binary("-", gameVar("h"), localVar("a"), num(-1))
        }
        val expected = template("main", param("a")) {
            set(gameVar("g"), num("%math(%var(local-a)+1)"))
            binary("-", gameVar("h"), localVar("a"), num(-1))
        }
        assertEquals(expected.blocks.json(), optimize(listOf(before), convert).single().blocks.json())
    }

    // ---- merging selections ----

    private fun CodegenCtx.select(target: VarItem) = selectObject("PlayerName", args { singleton(target) })
    private fun CodegenCtx.deselect() = selectObject("Reset", Args.create())
    private fun CodegenCtx.logTo(target: VarItem, value: VarItem) { select(target); log(value); deselect() }

    private fun assertMerged(expected: Int, vararg before: CodeData) {
        val after = optimize(before.toList(), SelectionMerging)
        assertEquals(expected, after[0].blocks.count { it is SelectObject }, after[0].blocks.json().joinToString("\n"))
        assertSameBehavior(before.toList(), after)
    }

    private fun event(body: CodegenCtx.() -> Unit) =
        CodeData(listOf(PlayerEvent("main")) + CodegenCtx().also(body).blocks)

    @Test
    fun `actions on the same player share a selection`() {
        assertMerged(2, event {
            set(lineVar("p"), gameValue("UUID"))
            logTo(gameValue("UUID"), num(1))
            binary("+", lineVar("t"), num(1), num(1))
            ifVar("=", args { singleton(lineVar("t")); singleton(num(2)) }) { set(lineVar("t"), gameValue("Location")) }
            logTo(lineVar("p"), lineVar("t"))
            logTo(lineVar("p"), num(3))
            log(num(4))
        })
        // The value of a variable doesn't have to be known, as long as it stays the same.
        assertMerged(2, template("main") {
            set(lineVar("p"), gameVar("g"))
            repeat(3) { logTo(lineVar("p"), num(it)) }
            log(num(4))
        })
        // Functions that only set variables don't care about the selection.
        assertMerged(2, event {
            logTo(gameValue("UUID"), num(1))
            callFunction("init", args { singleton("return", lineVar("t")) })
            logTo(gameValue("UUID"), lineVar("t"))
            log(num(4))
        }, template("init", ret) { set(returnVar(), num(5)) })
    }

    @Test
    fun `code does not move into a selection that could be empty`() {
        for(name in listOf("a", Interpreter.OFFLINE)) {
            // Nothing else needs the message.
            assertMerged(2, template("main") {
                logTo(str(name), num(1))
                set(lineVar("t"), num(2))
                logTo(str(name), lineVar("t"))
                log(num(3))
            })
            assertMerged(4, template("main") {
                logTo(str(name), num(1))
                setVar("+=", args { singleton(gameVar("score")); singleton(num(1)) })
                logTo(str(name), num(2))
                log(num(3))
            })
            assertMerged(4, template("main") {
                logTo(str(name), num(1))
                set(lineVar("t"), num(2))
                logTo(str(name), lineVar("t"))
                log(lineVar("t"))
            })
            // Another player can be selected right away, but not if they need something from in between.
            assertMerged(3, template("main") { logTo(str(name), num(1)); logTo(str("b"), num(2)); log(num(3)) })
            assertMerged(4, template("main") {
                logTo(str(name), num(1))
                set(lineVar("t"), num(2))
                logTo(str("b"), lineVar("t"))
                log(num(3))
            })
        }
        assertMerged(2, event {
            logTo(gameValue("UUID"), num(1))
            setVar("+=", args { singleton(gameVar("score")); singleton(num(1)) })
            logTo(gameValue("UUID"), num(2))
            log(num(3))
        })
    }

    @Test
    fun `selections are kept if merging them would change something`() {
        fun assertKept(between: CodegenCtx.() -> Unit) = assertMerged(4, template("main") {
            set(lineVar("p"), str("a"))
            set(lineVar("q"), gameVar("g"))
            logTo(lineVar("q"), num(1))
            between()
            logTo(lineVar("q"), num(2))
            log(num(3))
        }, template("send", ret) { log(num(9)) })

        assertKept { log(num(0)) }
        assertKept { set(lineVar("q"), str("b")) }
        assertKept { set(lineVar("t"), gameValue("Location", "Selection")); setVar("=", args { singleton(gameVar("x")); singleton(lineVar("t")) }) }
        assertKept { callFunction("send", args { singleton("return", lineVar("t")) }) }
        // The caller would be left with the selection.
        assertKept { ifVar("=", args { singleton(gameVar("g")); singleton(num(0)) }) { control("Return", Args.create()) } }

        val waits = template("main") {
            logTo(str("a"), num(1))
            control("Wait", Args.create())
            logTo(str("a"), num(2))
            log(num(3))
        }
        assertEquals(waits.blocks, optimize(listOf(waits), SelectionMerging).single().blocks)
        val codes = template("main") {
            logTo(str("a"), num(1))
            set(gameVar("x"), str("%selected"))
            logTo(str("a"), num(2))
        }
        assertEquals(codes.blocks, optimize(listOf(codes), SelectionMerging).single().blocks)
    }

    private fun CodegenCtx.range(count: Int, body: CodegenCtx.(VarItem) -> Unit) {
        val counter = lineVar("i")
        repeat(" Range ", args { singleton(counter); singleton(num(1)); singleton(num(count)) }) { body(counter) }
    }

    /** Checks how many selections are left inside of loops, and that there are [total] of them overall. */
    private fun assertMoved(insideLoops: Int, total: Int, before: CodeData) {
        assertMerged(total, before)
        val blocks = optimize(listOf(before), SelectionMerging)[0].blocks
        var depth = 0
        val inside = blocks.count { element ->
            if(element is Bracket && element.kind == Bracket.Kind.REPEAT) depth += if(element.direction == Bracket.Direction.OPEN) 1 else -1
            element is SelectObject && depth > 0
        }
        assertEquals(insideLoops, inside, blocks.json().joinToString("\n"))
    }

    @Test
    fun `loops select the same player once`() {
        for(count in listOf(0, 1, 3)) {
            // The event's player is always there, so anything can be moved.
            assertMoved(0, 2, event {
                range(count) { i ->
                    setVar("+=", args { singleton(gameVar("score")); singleton(num(1)) })
                    set(lineVar("p"), gameValue("UUID"))
                    logTo(gameValue("UUID"), i)
                    ifVar("=", args { singleton(gameVar("score")); singleton(num(2)) }) { control("StopRepeat", Args.create()) }
                }
                log(num(9))
            })
            for(name in listOf("a", Interpreter.OFFLINE)) {
                assertMoved(0, 2, template("main") {
                    range(count) { i ->
                        binary("+", lineVar("t"), i, num(1))
                        logTo(str(name), lineVar("t"))
                    }
                    log(num(9))
                })
                // These would be skipped if the player is offline.
                assertMoved(2, 2, template("main") {
                    range(count) { i ->
                        setVar("+=", args { singleton(gameVar("score")); singleton(num(1)) })
                        logTo(str(name), i)
                    }
                    log(num(9))
                })
                assertMoved(2, 2, template("main") {
                    range(count) { i ->
                        binary("+", lineVar("t"), i, num(1))
                        logTo(str(name), i)
                        ifVar("=", args { singleton(lineVar("t")); singleton(num(3)) }) { control("StopRepeat", Args.create()) }
                    }
                    log(num(9))
                })
            }
        }
        // Loops inside of other loops
        assertMoved(0, 2, event { range(2) { range(2) { i -> logTo(gameValue("UUID"), i) } }; log(num(9)) })
    }

    @Test
    fun `selections stay in loops that need them`() {
        // A different player each time
        assertMoved(2, 2, template("main") {
            range(3) { i ->
                binary("String", lineVar("p"), str("p"), i)
                logTo(lineVar("p"), num(1))
            }
            log(num(9))
        })
        // Something else happens without a selection
        assertMoved(2, 2, event { range(3) { i -> log(i); logTo(gameValue("UUID"), i) }; log(num(9)) })
        // The loop is left with the player still selected
        assertMoved(2, 2, event {
            range(3) { i ->
                select(gameValue("UUID"))
                log(i)
                ifVar("=", args { singleton(i); singleton(num(2)) }) { control("StopRepeat", Args.create()) }
                deselect()
            }
            log(num(9))
        })
        // Something is already selected, which matters if there are no iterations
        assertMoved(2, 3, event { select(str("b")); range(0) { i -> logTo(gameValue("UUID"), i) }; log(num(9)) })
    }

    @Test
    fun `variables that exist are not checked again`() {
        fun CodegenCtx.init(value: Int) = ifVar("VarExists", args { singleton(gameVar("o")) }, "NOT") {
            setVar("CreateDict", args { singleton(gameVar("o")) })
            log(num(value))
        }
        fun assertChecks(expected: Int, vararg before: CodeData) {
            val after = optimize(before.toList(), ExistenceChecks)
            assertEquals(expected, after[0].blocks.count { it is IfVariable && it.action == "VarExists" })
            assertSameBehavior(before.toList(), after)
        }
        assertChecks(1, template("main") { init(1); log(num(0)); init(2); init(3) })
        assertChecks(1, template("main") { init(1); range(2) { init(2) } })
        // Only one of the branches creates it
        assertChecks(2, template("main") {
            ifVar("=", args { singleton(gameVar("a")); singleton(num(1)) }) { init(1) }
            init(2)
        })
        assertChecks(1, template("main") { set(gameVar("o"), num(1)); init(1); ifVar("VarExists", args { singleton(gameVar("x")) }) { log(num(1)) } })
        // Creating it is skipped if the player is offline
        assertChecks(2, template("main") { select(str(Interpreter.OFFLINE)); init(1); deselect(); init(2) })

        val purges = template("main") { init(1); setVar("PurgeVars", args { singleton(str("o")) }); init(2) }
        assertEquals(purges.blocks, optimize(listOf(purges), ExistenceChecks).single().blocks)
    }

    @Test
    fun `variables keep their value if nobody is selected`() {
        fun program(select: CodegenCtx.() -> Unit, deselect: CodegenCtx.() -> Unit, vararg functions: CodeData) =
            listOf(template("main") {
                set(lineVar("found"), num(0))
                select()
                set(lineVar("found"), num(1))
                deselect()
                ifVar("=", args { singleton(lineVar("found")); singleton(num(1)) }) { log(str("online")) }
                elseBlock { log(str("offline")) }
            }) + functions

        for([name, expected] in listOf("a" to "online", Interpreter.OFFLINE to "offline")) {
            fun CodegenCtx.call(name: String) = callFunction(name, args { singleton("return", lineVar("_")) })
            val direct = program({ select(str(name)) }, { deselect() })
            // Functions can change the selection of their caller.
            val nested = program(
                { call("select") }, { call("deselect") },
                template("select", ret) { select(str(name)) }, template("deselect", ret) { deselect() }
            )
            for(before in listOf(direct, nested)) {
                val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
                assertEquals(listOf(expected), Interpreter(after, false).run("main"))
                assertSameBehavior(before, after)
            }
        }
    }

    @Test
    fun `resets that do not matter are removed`() {
        // Another player is selected right after.
        assertMerged(3, event { logTo(gameValue("UUID"), num(1)); logTo(str("b"), num(2)); log(num(3)) })
        val body: CodegenCtx.() -> Unit = { logTo(str("a"), num(1)) }
        assertMerged(1, event(body))
        // The caller could still do something without a selection.
        assertMerged(2, template("main", body = body))
    }

    @Test
    fun `random numbers are only promoted if they are rolled once`() {
        fun roll(use: CodegenCtx.() -> Unit) = template("main", param("a")) {
            setVar("RandomNumber", args {
                singleton(blockTag("Rounding Mode", "Whole number")); singleton(lineVar("t")); singleton(num(1)); singleton(num(6))
            })
            use()
        }
        assertPromoted(template("main", param("a")) {
            binary("+", localVar("x"), num("%random(1,6)"), localVar("a"))
        }, roll { binary("+", localVar("x"), lineVar("t"), localVar("a")) })
        assertNotPromoted(roll { log(lineVar("t")) })
    }

    @Test
    fun `texts do not grow past the limit`() {
        val main = template("main") {
            set(localVar("x"), num(1))
            repeat(100) { binary("+", localVar("x"), localVar("x"), num(1)) }
            log(localVar("x"))
        }
        val after = optimize(listOf(main), TextCodePromotion(100))
        assertSameBehavior(listOf(main), after)
        assertTrue(after.single().blocks.size < 25)
        for(element in after.single().blocks) {
            for(text in Regex("%math[^\"]*").findAll(element.json().toString())) assertTrue(text.value.length <= 100)
        }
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

    private inner class ProgramGenerator(private val random: Random, private val selections: Boolean = false, private val offline: Boolean = false) {
        fun generate(size: Int): List<CodeData> {
            val functions = mutableListOf<CodeData>()
            for(idx in 0..3) {
                functions.add(template(
                    "f$idx", ret, ParameterItem("local-<this>", DfType.VARIABLE), param("a"), param("b")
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
            if(selections && depth < 4 && random.nextInt(10) == 0) {
                repeat(" Range ", args { singleton(lineVar("i$depth")); singleton(num(1)); singleton(num(random.nextInt(4))) }) {
                    val player = listOf(str(if(offline) Interpreter.OFFLINE else "a"), gameValue("UUID")).random(random)
                    repeat(random.nextInt(1, 4)) {
                        if(random.nextBoolean()) binary("+", lineVar(names.random(random)), lineVar("i$depth"), value())
                        if(random.nextInt(5) == 0) statements(1, callable, depth + 1, true)
                        logTo(player, value())
                    }
                }
                return
            }
            if(selections && random.nextInt(12) == 0) {
                ifVar("VarExists", args { singleton(gameVar("o")) }, "NOT") {
                    setVar("CreateDict", args { singleton(gameVar("o")) })
                    log(num(random.nextInt(9)))
                }
                return
            }
            if(selections && random.nextInt(2) == 0) {
                val name = str(if(offline) Interpreter.OFFLINE else "a")
                select(listOf(name, gameValue("UUID"), lineVar("t-1"), lineVar("local-a")).random(random))
                if(depth < 4 && random.nextInt(4) == 0) statements(1, callable, depth + 1, inLoop) else log(value())
                if(random.nextInt(8) > 0) deselect()
                return
            }
            when(random.nextInt(32)) {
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
                        singleton("local-<this>", if(random.nextInt(4) == 0) gameVar("g") else lineVar(self))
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
                29 -> get("GetListValue", variable(), variable(), value())
                30, 31 -> {
                    // A chain of temporary values.
                    var last = value()
                    repeat(random.nextInt(2, 5)) {
                        val next = lineVar(names.random(random))
                        when(random.nextInt(6)) {
                            0 -> get("GetDictValue", next, last, str("k"))
                            1 -> binary("String", next, str("a"), last)
                            2 -> binary("/", next, last, value())
                            else -> binary(listOf("+", "-", "x").random(random), next, last, value())
                        }
                        last = next
                    }
                    log(last)
                }
                19 -> if(depth > 0 && random.nextInt(3) == 0) control("Return", Args.create())
            }
        }
    }

    /**
     * Programs with objects of several classes, which have virtual methods, and hold other objects in their fields.
     * Variables starting with `o` always hold an object, and the others always hold a number.
     */
    private inner class ObjectProgramGenerator(private val random: Random) {
        private val classes = listOf("A", "B", "C")
        private val objects = listOf("o1", "o2", "o3")
        private val numbers = listOf("n1", "n2", "n3")
        private var loops = 0

        fun generate(size: Int): List<CodeData> = buildList {
            for(clazz in classes) for([idx, method] in listOf("first", "second", "only$clazz").withIndex()) {
                add(template("$clazz.$method", ret, self) {
                    prepare()
                    statements(random.nextInt(1, 6), listOf("first", "second").take(idx), "local-<this>", 1)
                    set(returnVar(), number())
                    if(random.nextBoolean()) control("Return", Args.create())
                })
            }
            add(template("main") {
                prepare()
                statements(size, listOf("first", "second") + classes.map { "only$it" }, null, 0)
                for(name in numbers) log(lineVar(name))
                for(name in objects) log(lineVar(name))
            })
        }.shuffled(random)

        private fun CodegenCtx.prepare() {
            for(name in objects) new(name)
            for(name in numbers) set(lineVar(name), num(random.nextInt(4)))
        }

        private fun CodegenCtx.new(name: String) {
            create(lineVar(name), classes.random(random))
            if(random.nextBoolean()) setField(lineVar(name), "k", number())
        }

        private fun CodegenCtx.number(): VarItem =
            if(random.nextInt(3) == 0) num(random.nextInt(5)) else lineVar(numbers.random(random))

        private fun CodegenCtx.statements(count: Int, methods: List<String>, self: String?, depth: Int) {
            repeat(count) { statement(methods, self, depth) }
        }

        private fun CodegenCtx.statement(methods: List<String>, self: String?, depth: Int) {
            val target = (objects + listOfNotNull(self)).random(random)
            val out = lineVar(numbers.random(random))
            when(random.nextInt(17)) {
                0, 1 -> new(objects.random(random))
                2, 3 -> setField(lineVar(target), listOf("k", "l").random(random), number())
                4, 5 -> getField(out, lineVar(target), listOf("k", "l").random(random))
                6 -> set(lineVar(objects.random(random)), lineVar(target))
                7 -> setField(gameVar("object.X"), "f${random.nextInt(3)}", lineVar(target))
                8 -> {
                    // The field might not be set, so there has to be something to replace the object with.
                    val field = "f${random.nextInt(3)}"
                    new("o1")
                    setField(gameVar("object.X"), field, lineVar("o1"))
                    getField(lineVar(objects.random(random)), gameVar("object.X"), field)
                }
                9, 10, 11 -> if(methods.isNotEmpty()) {
                    val method = methods.random(random)
                    // Only one of the classes has this method, so the types would not allow calling it on any other.
                    if(method.startsWith("only")) {
                        create(lineVar("o1"), method.removePrefix("only"))
                        callVirtual(method, "o1", out)
                    } else callVirtual(method, target, out)
                }
                12 -> setVar("+", args { singleton(out); plural(number(), number()) })
                13 -> log(number())
                14 -> if(depth < 3) {
                    ifVar("<", args { singleton(number()); singleton(number()) }) {
                        statements(random.nextInt(1, 4), methods, self, depth + 1)
                        if(self != null && random.nextInt(4) == 0) {
                            set(returnVar(), number())
                            control("Return", Args.create())
                        }
                    }
                    if(random.nextBoolean()) elseBlock { statements(random.nextInt(1, 4), methods, self, depth + 1) }
                }
                15, 16 -> if(depth < 3) {
                    val counter = lineVar("local-i${loops++}")
                    set(counter, num(random.nextInt(3)))
                    repeat("Forever", Args.create()) {
                        val limit = if(random.nextBoolean()) num(3) else lineVar("n1")
                        ifVar(listOf("<", "<=").random(random), args { singleton(counter); singleton(limit) }, "NOT") {
                            control("StopRepeat", Args.create())
                        }
                        if(random.nextBoolean()) log(counter)
                        statements(random.nextInt(1, 4), methods, self, depth + 1)
                        setVar("+", args { singleton(counter); plural(counter, num(random.nextInt(1, 3))) })
                    }
                    if(random.nextInt(4) == 0) log(counter)
                }
            }
        }
    }

    @Test
    fun `random programs with objects behave the same after optimizing`() {
        var stepsBefore = 0L
        var stepsAfter = 0L
        // This stays on a single thread, and skips programs that run for long, to go easy on the machine.
        for(seed in 0..<200) {
            val random = Random(seed)
            val before = ObjectProgramGenerator(random).generate(random.nextInt(5, 25))
            val old = Interpreter(before, false, maxSteps = 20_000)
            try { old.run("main") } catch(_: Interpreter.OutOfSteps) { continue }

            assertSameBehavior(before, optimize(before, VirtualCallResolution), "virtual calls, seed $seed")
            assertSameBehavior(before, optimize(before, ObjectFlattening), "objects, seed $seed")
            assertSameBehavior(before, optimize(before, NativeLoops), "loops, seed $seed")
            val after = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
            assertSameBehavior(before, after, "all, seed $seed")

            stepsBefore += old.steps
            stepsAfter += Interpreter(after, false).also { it.run("main") }.steps
        }
        println("Steps: $stepsBefore before, $stepsAfter after")
        assertTrue(stepsAfter < stepsBefore)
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
            assertSameBehavior(before, optimize(before, TextCodePromotion()), "text codes, seed $seed")
            assertSameBehavior(before, optimize(before, inlining), "inlining, seed $seed")
            val split = optimize(before, splitting)
            assertFits(split, maxLength, "seed $seed")
            assertSameBehavior(before, split, "splitting, seed $seed")
            assertSameBehavior(before, optimize(before, deadFunctions), "dead functions, seed $seed")
            val all = optimize(
                before, ConditionSimplification, inlining, ConditionSimplification, deadFunctions,
                TextCodePromotion(), splitting
            )
            assertFits(all, maxLength, "seed $seed")
            assertSameBehavior(before, all, "all, seed $seed")
            // The entire pipeline is a lot slower, so this only tries some of them.
            if(seed % 10 == 0) {
                val pipeline = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
                assertSameBehavior(before, pipeline, "pipeline, seed $seed")
            }
        }
    }

    @Test
    fun `random programs behave the same after merging selections`() {
        var removed = 0
        // This stays on a single thread, and skips programs that run for long, to go easy on the machine.
        for(seed in 0..<400) {
            val random = Random(seed)
            val offline = seed % 2 == 0
            val generated = ProgramGenerator(random, selections = true, offline).generate(random.nextInt(5, 30))
            val before = generated.map { data ->
                if(data.name() == "main" && seed % 4 < 2) CodeData(listOf(PlayerEvent("main")) + data.blocks.drop(1)) else data
            }
            try { Interpreter(before, false, maxSteps = 20_000).run("main") } catch(_: Interpreter.OutOfSteps) { continue }

            val after = optimize(before, SelectionMerging)
            assertSameBehavior(before, after, "merging, seed $seed")
            assertSameBehavior(before, optimize(before, ExistenceChecks), "existence, seed $seed")
            assertSameBehavior(before, optimize(before, TextCodePromotion(convertArithmetic = true)), "text codes, seed $seed")
            assertSameBehavior(before, optimize(before, CopyElision), "copy elision, seed $seed")
            assertSameBehavior(before, optimize(before, ConditionSimplification), "conditions, seed $seed")
            assertSameBehavior(before, optimize(before, FunctionInlining(60)), "inlining, seed $seed")
            val pipeline = optimize(before, *TemplateOptimization.pipeline(setOf("main")).toTypedArray())
            assertSameBehavior(before, pipeline, "pipeline, seed $seed")
            removed += before.sumOf { it.blocks.size } - after.sumOf { it.blocks.size }
        }
        println("Selection blocks removed: $removed")
        assertTrue(removed > 100)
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
