package checker;

import generated.AlphaCompilerBaseVisitor;
import generated.AlphaCompilerParser;

// It's good practice to specify the return type, which defaults to Object.
public class SecondVisitor extends AlphaCompilerBaseVisitor<Object> {

    // CORRECTED: Method name changed from visitAssignSingleCommand to visitAssignSC
    @Override
    public Object visitAssignSC(AlphaCompilerParser.AssignSCContext ctx) {
        // REMOVED: Cannot access ctx.x. Replaced with a simple message.
        System.out.println("Visiting an Assign node...");
        return super.visitAssignSC(ctx);
    }

    // CORRECTED: Method name changed from visitCallSingleCommand to visitCallSC
    @Override
    public Object visitCallSC(AlphaCompilerParser.CallSCContext ctx) {
        // REMOVED: Cannot access ctx.x.
        System.out.println("Visiting a Call node...");
        return super.visitCallSC(ctx);
    }

    // This method name was already correct
    @Override
    public Object visitConstDeclarationAST(AlphaCompilerParser.ConstDeclarationASTContext ctx) {
        // REMOVED: Cannot access ctx.x.
        System.out.println("Visiting a Const Declaration node...");
        return super.visitConstDeclarationAST(ctx);
    }

    // This method name was already correct
    @Override
    public Object visitVarDeclarationAST(AlphaCompilerParser.VarDeclarationASTContext ctx) {
        // REMOVED: Cannot access ctx.x.
        System.out.println("Visiting a Var Declaration node...");
        return super.visitVarDeclarationAST(ctx);
    }

    // This method name was already correct
    @Override
    public Object visitTypeDenoter(AlphaCompilerParser.TypeDenoterContext ctx) {
        // REMOVED: Cannot access ctx.x.
        System.out.println("Visiting a Type Denoter node...");
        return super.visitTypeDenoter(ctx);
    }

    // CORRECTED: Method name changed from visitIdPrimaryExpression to visitIdPE
    @Override
    public Object visitIdPE(AlphaCompilerParser.IdPEContext ctx) {
        // REMOVED: Cannot access ctx.x.
        System.out.println("Visiting an ID Primary Expression node...");
        return super.visitIdPE(ctx);
    }
}