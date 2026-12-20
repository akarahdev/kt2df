package dev.akarah.kt2df.compiler.compiler

import org.jetbrains.kotlin.ir.IrElement
import org.jetbrains.kotlin.ir.declarations.*
import org.jetbrains.kotlin.ir.expressions.*
import org.jetbrains.kotlin.ir.util.render
import org.jetbrains.kotlin.ir.visitors.IrVisitorVoid
import org.jetbrains.kotlin.ir.visitors.acceptChildrenVoid
import java.io.File

class LogGenerationVisitor : IrVisitorVoid() {
    val sb = StringBuilder()
    var indent = 0

    /**
     * Logs the visitor method that was dispatched to, along with the rendered element,
     * then recurses into the element's children.
     */
    private fun visit(method: String, element: IrElement) {
        log("[$method] ${element.render()}")
        indent += 4
        element.acceptChildrenVoid(this)
        indent -= 4
    }

    fun log(obj: Any) {
        sb.append(" ".repeat(indent))
            .append(" ")
            .append(obj.toString())
            .append('\n')
    }

    fun writeLog() {
        File("./ir.txt").writeText(sb.toString())
    }

    override fun visitElement(element: IrElement) = visit("visitElement", element)
    override fun visitDeclaration(declaration: IrDeclarationBase) = visit("visitDeclaration", declaration)
    override fun visitValueParameter(declaration: IrValueParameter) = visit("visitValueParameter", declaration)
    override fun visitClass(declaration: IrClass) = visit("visitClass", declaration)
    override fun visitAnonymousInitializer(declaration: IrAnonymousInitializer) = visit("visitAnonymousInitializer", declaration)
    override fun visitTypeParameter(declaration: IrTypeParameter) = visit("visitTypeParameter", declaration)
    override fun visitFunction(declaration: IrFunction) = visit("visitFunction", declaration)
    override fun visitConstructor(declaration: IrConstructor) = visit("visitConstructor", declaration)
    override fun visitEnumEntry(declaration: IrEnumEntry) = visit("visitEnumEntry", declaration)
    override fun visitField(declaration: IrField) = visit("visitField", declaration)
    override fun visitLocalDelegatedProperty(declaration: IrLocalDelegatedProperty) = visit("visitLocalDelegatedProperty", declaration)
    override fun visitModuleFragment(declaration: IrModuleFragment) = visit("visitModuleFragment", declaration)
    override fun visitProperty(declaration: IrProperty) = visit("visitProperty", declaration)
    override fun visitScript(declaration: IrScript) = visit("visitScript", declaration)
    override fun visitReplSnippet(declaration: IrReplSnippet) = visit("visitReplSnippet", declaration)
    override fun visitSimpleFunction(declaration: IrSimpleFunction) = visit("visitSimpleFunction", declaration)
    override fun visitTypeAlias(declaration: IrTypeAlias) = visit("visitTypeAlias", declaration)
    override fun visitVariable(declaration: IrVariable) = visit("visitVariable", declaration)
    override fun visitPackageFragment(declaration: IrPackageFragment) = visit("visitPackageFragment", declaration)
    override fun visitExternalPackageFragment(declaration: IrExternalPackageFragment) = visit("visitExternalPackageFragment", declaration)
    override fun visitFile(declaration: IrFile) = visit("visitFile", declaration)
    override fun visitExpression(expression: IrExpression) = visit("visitExpression", expression)
    override fun visitBody(body: IrBody) = visit("visitBody", body)
    override fun visitExpressionBody(body: IrExpressionBody) = visit("visitExpressionBody", body)
    override fun visitBlockBody(body: IrBlockBody) = visit("visitBlockBody", body)
    override fun visitDeclarationReference(expression: IrDeclarationReference) = visit("visitDeclarationReference", expression)
    override fun visitMemberAccess(expression: IrMemberAccessExpression<*>) = visit("visitMemberAccess", expression)
    override fun visitFunctionAccess(expression: IrFunctionAccessExpression) = visit("visitFunctionAccess", expression)
    override fun visitConstructorCall(expression: IrConstructorCall) = visit("visitConstructorCall", expression)
    override fun visitAnnotation(expression: IrAnnotation) = visit("visitAnnotation", expression)
    override fun visitSingletonReference(expression: IrGetSingletonValue) = visit("visitSingletonReference", expression)
    override fun visitGetObjectValue(expression: IrGetObjectValue) = visit("visitGetObjectValue", expression)
    override fun visitGetEnumValue(expression: IrGetEnumValue) = visit("visitGetEnumValue", expression)
    override fun visitRawFunctionReference(expression: IrRawFunctionReference) = visit("visitRawFunctionReference", expression)
    override fun visitContainerExpression(expression: IrContainerExpression) = visit("visitContainerExpression", expression)
    override fun visitBlock(expression: IrBlock) = visit("visitBlock", expression)
    override fun visitComposite(expression: IrComposite) = visit("visitComposite", expression)
    override fun visitReturnableBlock(expression: IrReturnableBlock) = visit("visitReturnableBlock", expression)
    override fun visitInlinedFunctionBlock(inlinedBlock: IrInlinedFunctionBlock) = visit("visitInlinedFunctionBlock", inlinedBlock)
    override fun visitSyntheticBody(body: IrSyntheticBody) = visit("visitSyntheticBody", body)
    override fun visitBreakContinue(jump: IrBreakContinue) = visit("visitBreakContinue", jump)
    override fun visitBreak(jump: IrBreak) = visit("visitBreak", jump)
    override fun visitContinue(jump: IrContinue) = visit("visitContinue", jump)
    override fun visitCall(expression: IrCall) = visit("visitCall", expression)
    override fun visitCallableReference(expression: IrCallableReference<*>) = visit("visitCallableReference", expression)
    override fun visitFunctionReference(expression: IrFunctionReference) = visit("visitFunctionReference", expression)
    override fun visitPropertyReference(expression: IrPropertyReference) = visit("visitPropertyReference", expression)
    override fun visitLocalDelegatedPropertyReference(expression: IrLocalDelegatedPropertyReference) = visit("visitLocalDelegatedPropertyReference", expression)
    override fun visitRichCallableReference(expression: IrRichCallableReference<*>) = visit("visitRichCallableReference", expression)
    override fun visitRichFunctionReference(expression: IrRichFunctionReference) = visit("visitRichFunctionReference", expression)
    override fun visitRichPropertyReference(expression: IrRichPropertyReference) = visit("visitRichPropertyReference", expression)
    override fun visitClassReference(expression: IrClassReference) = visit("visitClassReference", expression)
    override fun visitConst(expression: IrConst) = visit("visitConst", expression)
    override fun visitConstantValue(expression: IrConstantValue) = visit("visitConstantValue", expression)
    override fun visitConstantPrimitive(expression: IrConstantPrimitive) = visit("visitConstantPrimitive", expression)
    override fun visitConstantObject(expression: IrConstantObject) = visit("visitConstantObject", expression)
    override fun visitConstantArray(expression: IrConstantArray) = visit("visitConstantArray", expression)
    override fun visitDelegatingConstructorCall(expression: IrDelegatingConstructorCall) = visit("visitDelegatingConstructorCall", expression)
    override fun visitDynamicExpression(expression: IrDynamicExpression) = visit("visitDynamicExpression", expression)
    override fun visitDynamicOperatorExpression(expression: IrDynamicOperatorExpression) = visit("visitDynamicOperatorExpression", expression)
    override fun visitDynamicMemberExpression(expression: IrDynamicMemberExpression) = visit("visitDynamicMemberExpression", expression)
    override fun visitEnumConstructorCall(expression: IrEnumConstructorCall) = visit("visitEnumConstructorCall", expression)
    override fun visitErrorExpression(expression: IrErrorExpression) = visit("visitErrorExpression", expression)
    override fun visitErrorCallExpression(expression: IrErrorCallExpression) = visit("visitErrorCallExpression", expression)
    override fun visitFieldAccess(expression: IrFieldAccessExpression) = visit("visitFieldAccess", expression)
    override fun visitGetField(expression: IrGetField) = visit("visitGetField", expression)
    override fun visitSetField(expression: IrSetField) = visit("visitSetField", expression)
    override fun visitFunctionExpression(expression: IrFunctionExpression) = visit("visitFunctionExpression", expression)
    override fun visitGetClass(expression: IrGetClass) = visit("visitGetClass", expression)
    override fun visitInstanceInitializerCall(expression: IrInstanceInitializerCall) = visit("visitInstanceInitializerCall", expression)
    override fun visitLoop(loop: IrLoop) = visit("visitLoop", loop)
    override fun visitWhileLoop(loop: IrWhileLoop) = visit("visitWhileLoop", loop)
    override fun visitDoWhileLoop(loop: IrDoWhileLoop) = visit("visitDoWhileLoop", loop)
    override fun visitReturn(expression: IrReturn) = visit("visitReturn", expression)
    override fun visitStringConcatenation(expression: IrStringConcatenation) = visit("visitStringConcatenation", expression)
    override fun visitSuspensionPoint(expression: IrSuspensionPoint) = visit("visitSuspensionPoint", expression)
    override fun visitSuspendableExpression(expression: IrSuspendableExpression) = visit("visitSuspendableExpression", expression)
    override fun visitThrow(expression: IrThrow) = visit("visitThrow", expression)
    override fun visitTry(aTry: IrTry) = visit("visitTry", aTry)
    override fun visitCatch(aCatch: IrCatch) = visit("visitCatch", aCatch)
    override fun visitTypeOperator(expression: IrTypeOperatorCall) = visit("visitTypeOperator", expression)
    override fun visitValueAccess(expression: IrValueAccessExpression) = visit("visitValueAccess", expression)
    override fun visitGetValue(expression: IrGetValue) = visit("visitGetValue", expression)
    override fun visitSetValue(expression: IrSetValue) = visit("visitSetValue", expression)
    override fun visitVararg(expression: IrVararg) = visit("visitVararg", expression)
    override fun visitSpreadElement(spread: IrSpreadElement) = visit("visitSpreadElement", spread)
    override fun visitWhen(expression: IrWhen) = visit("visitWhen", expression)
    override fun visitBranch(branch: IrBranch) = visit("visitBranch", branch)
    override fun visitElseBranch(branch: IrElseBranch) = visit("visitElseBranch", branch)
}
