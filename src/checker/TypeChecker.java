package checker;

import generated.AlphaCompilerBaseVisitor;
import generated.AlphaCompilerParser;
import org.antlr.v4.runtime.Token;

import java.util.ArrayList;

public class TypeChecker extends AlphaCompilerBaseVisitor<Object> {
    private TablaSimbolos laTabla;
    private ArrayList<String> errorList;
    public TypeChecker(){
        this.laTabla = new TablaSimbolos();
        this.errorList = new ArrayList<>();
    }
    private void reportError(String errorMsg, Token offendingSymbol){
        this.errorList.add("Type ERROR: - line "
                +offendingSymbol.getLine()+": "+offendingSymbol.getCharPositionInLine()+" "+errorMsg+
                " "+ " ("+ offendingSymbol.getText()+")");
    }

    private boolean hasErrors(){
        return this.errorList.isEmpty();
    }

    @Override
    public Object visitProgram(AlphaCompilerParser.ProgramContext ctx) {
        return super.visitProgram(ctx);
    }

    @Override
    public Object visitCommand(AlphaCompilerParser.CommandContext ctx) {
        return super.visitCommand(ctx);
    }

    @Override
    public Object visitAssignSC(AlphaCompilerParser.AssignSCContext ctx) {
        return super.visitAssignSC(ctx);
    }

    @Override
    public Object visitCallSC(AlphaCompilerParser.CallSCContext ctx) {
        return super.visitCallSC(ctx);
    }

    @Override
    public Object visitIfSingleCommand(AlphaCompilerParser.IfSingleCommandContext ctx) {
        return super.visitIfSingleCommand(ctx);
    }

    @Override
    public Object visitWhileSingleCommand(AlphaCompilerParser.WhileSingleCommandContext ctx) {
        return super.visitWhileSingleCommand(ctx);
    }

    @Override
    public Object visitLetSingleCommand(AlphaCompilerParser.LetSingleCommandContext ctx) {
        this.laTabla.openScope();
        visit(ctx.declaration());
        this.laTabla.imprimir();
        visit(ctx.singleCommand());
        this.laTabla.closeScope();

        return null;
        //super.visitLetSingleCommand(ctx); original
    }

    @Override
    public Object visitBeginEndSingleCommand(AlphaCompilerParser.BeginEndSingleCommandContext ctx) {
        return super.visitBeginEndSingleCommand(ctx);
    }

    @Override
    public Object visitDeclaration(AlphaCompilerParser.DeclarationContext ctx) {
        return super.visitDeclaration(ctx);
    }

    @Override
    public Object visitSingleMultipleDeclaration(AlphaCompilerParser.SingleMultipleDeclarationContext ctx) {
        return super.visitSingleMultipleDeclaration(ctx);
    }

    @Override
    public Object visitMethodMultipleDeclaration(AlphaCompilerParser.MethodMultipleDeclarationContext ctx) {
        return super.visitMethodMultipleDeclaration(ctx);
    }

    @Override
    public Object visitMethodDeclaration(AlphaCompilerParser.MethodDeclarationContext ctx) {
        return super.visitMethodDeclaration(ctx);
    }

    @Override
    public Object visitArgsDefinition(AlphaCompilerParser.ArgsDefinitionContext ctx) {
        return super.visitArgsDefinition(ctx);
    }

    @Override
    public Object visitConstDeclarationAST(AlphaCompilerParser.ConstDeclarationASTContext ctx) {
        return super.visitConstDeclarationAST(ctx);
    }

    @Override
    public Object visitVarDeclarationAST(AlphaCompilerParser.VarDeclarationASTContext ctx) {
        Token id = (Token) visit(ctx.ident());
        if (this.laTabla.buscarNivelActual(id.getText()) == null) {
            try {
                Integer type = (Integer) visit(ctx.typeDenoter());
                this.laTabla.insertar(id, type, ctx);
            } catch (TypeCheckException e) {

            }


            //super.visitVarDeclarationAST(ctx);
        }
        else {
            reportError("Variable already defined", id);
        }
        return null;
    }

    @Override
    public Object visitTypeDenoter(AlphaCompilerParser.TypeDenoterContext ctx) {
        int type =-1;
        Token t = (Token) visit(ctx.ident());
        String typeText = t.getText();
        switch  (typeText){
            case("int"):type=0;break;
            case("char"):type=1;break;
            case("bool"):type=2;break;
            case("void"):type=3;break;
            default:{
                reportError("Type name mismatch",t);
                // crear lista de errores, reporte de error y hacer que se caiga;
                throw new TypeCheckException();
            }

        }
        return type ;
        //super.visitTypeDenoter(ctx);
    }

    @Override
    public Object visitMethodCall(AlphaCompilerParser.MethodCallContext ctx) {
        return super.visitMethodCall(ctx);
    }

    @Override
    public Object visitArgsList(AlphaCompilerParser.ArgsListContext ctx) {
        return super.visitArgsList(ctx);
    }

    @Override
    public Object visitExpression(AlphaCompilerParser.ExpressionContext ctx) {
        return super.visitExpression(ctx);
    }

    @Override
    public Object visitNumPrimaryExpressionAST(AlphaCompilerParser.NumPrimaryExpressionASTContext ctx) {
        return super.visitNumPrimaryExpressionAST(ctx);
    }

    @Override
    public Object visitCharPrimaryExpression(AlphaCompilerParser.CharPrimaryExpressionContext ctx) {
        return super.visitCharPrimaryExpression(ctx);
    }

    @Override
    public Object visitBoolPrimaryExpression(AlphaCompilerParser.BoolPrimaryExpressionContext ctx) {
        return super.visitBoolPrimaryExpression(ctx);
    }

    @Override
    public Object visitIdPE(AlphaCompilerParser.IdPEContext ctx) {
        return super.visitIdPE(ctx);
    }

    @Override
    public Object visitGroupPrimaryExpressionAST(AlphaCompilerParser.GroupPrimaryExpressionASTContext ctx) {
        return super.visitGroupPrimaryExpressionAST(ctx);
    }

    @Override
    public Object visitCallPrimaryExpression(AlphaCompilerParser.CallPrimaryExpressionContext ctx) {
        return super.visitCallPrimaryExpression(ctx);
    }

    @Override
    public Object visitOperator(AlphaCompilerParser.OperatorContext ctx) {
        return super.visitOperator(ctx);
    }

    @Override
    public Object visitIdent(AlphaCompilerParser.IdentContext ctx) {

        return ctx.ID().getSymbol();
        //super.visitIdent(ctx);
    }
    public String toString ( )
    {
        if ( !hasErrors() ) return "0 errors";
        StringBuilder builder = new StringBuilder();
        for ( String s : this.errorList )
        {
            builder.append ( String.format( "%s\n", s ) );
        }
        return builder.toString();
    }
}
