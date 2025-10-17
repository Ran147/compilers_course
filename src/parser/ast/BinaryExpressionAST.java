package parser.ast;

// Representa una expresión binaria (ej: a + b).
public class BinaryExpressionAST extends ExpressionAST {
    public ExpressionAST E1, E2;
    public OperatorAST O;

    public BinaryExpressionAST(ExpressionAST e1, OperatorAST o, ExpressionAST e2) {
        this.E1 = e1;
        this.O = o;
        this.E2 = e2;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitBinaryExpressionAST(this, arg);
    }
}

