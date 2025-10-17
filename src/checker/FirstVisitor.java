package checker;

import generated.AlphaCompilerBaseVisitor;
import generated.AlphaCompilerParser;

// No need to import the Visitor interface when you extend the BaseVisitor
// import generated.AlphaCompilerVisitor;
// HACER QUE ESTE VISITOR PASE LA INFO AL SEGUNDO, ESTO SE HACE CON MAP
public class FirstVisitor extends AlphaCompilerBaseVisitor<Void> {

    private int count = 1;

    // This method is just an example of how you might get the result
    public int getCount() {
        return this.count;
    }

    @Override
    public Void visitProgram(AlphaCompilerParser.ProgramContext ctx) {
        count++;
        // The super call ensures that children of this node are also visited
        return super.visitProgram(ctx);
    }

    @Override
    public Void visitCommand(AlphaCompilerParser.CommandContext ctx) {
        count++;
        return super.visitCommand(ctx);
    }

    // CORRECTED: This was already correct, just showing the pattern
    @Override
    public Void visitAssignSC(AlphaCompilerParser.AssignSCContext ctx) {
        count++;
        return super.visitAssignSC(ctx);
    }

    // CORRECTED: This was also already correct
    @Override
    public Void visitCallSC(AlphaCompilerParser.CallSCContext ctx) {
        count++;
        return super.visitCallSC(ctx);
    }

    @Override
    public Void visitIfSingleCommand(AlphaCompilerParser.IfSingleCommandContext ctx) {
        count++;
        return super.visitIfSingleCommand(ctx);
    }

    @Override
    public Void visitWhileSingleCommand(AlphaCompilerParser.WhileSingleCommandContext ctx) {
        count++;
        return super.visitWhileSingleCommand(ctx);
    }

    @Override
    public Void visitLetSingleCommand(AlphaCompilerParser.LetSingleCommandContext ctx) {
        count++;
        return super.visitLetSingleCommand(ctx);
    }

    @Override
    public Void visitBeginEndSingleCommand(AlphaCompilerParser.BeginEndSingleCommandContext ctx) {
        count++;
        return super.visitBeginEndSingleCommand(ctx);
    }

    // DELETED: visitAssignSingleCommand and visitCallSingleCommand were incorrect duplicates

    @Override
    public Void visitDeclaration(AlphaCompilerParser.DeclarationContext ctx) {
        count++;
        return super.visitDeclaration(ctx);
    }

    @Override
    public Void visitConstDeclarationAST(AlphaCompilerParser.ConstDeclarationASTContext ctx) {
        count++;
        // REMOVED: ctx.x = this.count;
        return super.visitConstDeclarationAST(ctx);
    }

    @Override
    public Void visitVarDeclarationAST(AlphaCompilerParser.VarDeclarationASTContext ctx) {
        count++;
        // REMOVED: ctx.x = this.count;
        return super.visitVarDeclarationAST(ctx);
    }

    @Override
    public Void visitTypeDenoter(AlphaCompilerParser.TypeDenoterContext ctx) {
        count++;
        // REMOVED: ctx.x = this.count;
        return super.visitTypeDenoter(ctx);
    }

    @Override
    public Void visitExpression(AlphaCompilerParser.ExpressionContext ctx) {
        count++;
        return super.visitExpression(ctx);
    }

    @Override
    public Void visitNumPrimaryExpressionAST(AlphaCompilerParser.NumPrimaryExpressionASTContext ctx) {
        count++;
        return super.visitNumPrimaryExpressionAST(ctx);
    }

    // ADDED: Missing method for #CharPrimaryExpression
    @Override
    public Void visitCharPrimaryExpression(AlphaCompilerParser.CharPrimaryExpressionContext ctx) {
        count++;
        return super.visitCharPrimaryExpression(ctx);
    }

    // ADDED: Missing method for #BoolPrimaryExpression
    @Override
    public Void visitBoolPrimaryExpression(AlphaCompilerParser.BoolPrimaryExpressionContext ctx) {
        count++;
        return super.visitBoolPrimaryExpression(ctx);
    }

    // CORRECTED NAME: Was visitIdPrimaryExpression
    @Override
    public Void visitIdPE(AlphaCompilerParser.IdPEContext ctx) {
        count++;
        return super.visitIdPE(ctx);
    }

    @Override
    public Void visitGroupPrimaryExpressionAST(AlphaCompilerParser.GroupPrimaryExpressionASTContext ctx) {
        count++;
        return super.visitGroupPrimaryExpressionAST(ctx);
    }

    // ADDED: Missing method for #CallPrimaryExpression
    @Override
    public Void visitCallPrimaryExpression(AlphaCompilerParser.CallPrimaryExpressionContext ctx) {
        count++;
        return super.visitCallPrimaryExpression(ctx);
    }

    // DELETED: visitIdPrimaryExpression was incorrect

    @Override
    public Void visitOperator(AlphaCompilerParser.OperatorContext ctx) {
        count++;
        return super.visitOperator(ctx);
    }
}