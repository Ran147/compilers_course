package parser;

import parser.ast.*;

public class Printer extends AlphaCompilerBaseVisitorMANUAL {

    private int indent = 0;

    private void printIndent(String text) {
        for (int i = 0; i < indent; i++) {
            System.out.print("  ");
        }
        System.out.println(text);
    }

    @Override
    public Object visitProgramAST(ProgramAST p, Object arg) {
        printIndent("Program");
        indent++;
        if (p.C != null) p.C.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitAssignSCAST(AssignSCAST c, Object arg) {
        printIndent("AssignCommand");
        indent++;
        if (c.V != null) c.V.visit(this, null);
        if (c.E != null) c.E.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitCallSCAST(CallSCAST c, Object arg) {
        printIndent("CallCommand");
        indent++;
        printIndent("ID (" + c.id.getText() + ")");
        if (c.E != null) c.E.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitIfCommandAST(IfCommandAST c, Object arg) {
        printIndent("IfCommand");
        indent++;
        if (c.E != null) c.E.visit(this, null);
        if (c.C1 != null) c.C1.visit(this, null);
        if (c.C2 != null) c.C2.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitWhileCommandAST(WhileCommandAST c, Object arg) {
        printIndent("WhileCommand");
        indent++;
        if (c.E != null) c.E.visit(this, null);
        if (c.C != null) c.C.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitLetCommandAST(LetCommandAST c, Object arg) {
        printIndent("LetCommand");
        indent++;
        if (c.D != null) c.D.visit(this, null);
        if (c.C != null) c.C.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitSequentialCommandAST(SequentialCommandAST c, Object arg) {
        if (c.C1 != null) c.C1.visit(this, null);
        if (c.C2 != null) c.C2.visit(this, null);
        return null;
    }

    @Override
    public Object visitConstDeclarationAST(ConstDeclarationAST d, Object arg) {
        printIndent("ConstDeclaration");
        indent++;
        printIndent("ID (" + d.id.getText() + ")");
        if (d.E != null) d.E.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitVarDeclarationAST(VarDeclarationAST d, Object arg) {
        printIndent("VarDeclaration");
        indent++;
        printIndent("ID (" + d.id.getText() + ")");
        if (d.T != null) d.T.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitSequentialDeclarationAST(SequentialDeclarationAST d, Object arg) {
        if (d.D1 != null) d.D1.visit(this, null);
        if (d.D2 != null) d.D2.visit(this, null);
        return null;
    }

    @Override
    public Object visitBinaryExpressionAST(BinaryExpressionAST e, Object arg) {
        printIndent("BinaryExpression");
        indent++;
        if (e.E1 != null) e.E1.visit(this, null);
        if (e.O != null) e.O.visit(this, null);
        if (e.E2 != null) e.E2.visit(this, null);
        indent--;
        return null;
    }

    @Override
    public Object visitVnameExpressionAST(VnameExpressionAST e, Object arg) {
        if (e.V != null) e.V.visit(this, null);
        return null;
    }

    @Override
    public Object visitIntegerLiteralAST(IntegerLiteralAST e, Object arg) {
        printIndent("IntegerLiteral (" + e.num.getText() + ")");
        return null;
    }

    @Override
    public Object visitTypeDenoterAST(TypeDenoterAST t, Object arg) {
        printIndent("TypeDenoter (" + t.id.getText() + ")");
        return null;
    }

    @Override
    public Object visitVNameAST(VNameAST v, Object arg) {
        printIndent("VName (" + v.id.getText() + ")");
        return null;
    }

    @Override
    public Object visitOperatorAST(OperatorAST o, Object arg) {
        printIndent("Operator (" + o.op.getText() + ")");
        return null;
    }
}