package parser.ast;

// Representa el uso de una variable o identificador en una expresión.
public class VnameExpressionAST extends ExpressionAST {
    public VNameAST V;

    public VnameExpressionAST(VNameAST v) {
        this.V = v;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitVnameExpressionAST(this, arg);
    }
}

