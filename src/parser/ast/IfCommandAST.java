package parser.ast;

// Representa un comando condicional if-then-else.
public class IfCommandAST extends CommandAST {
    public ExpressionAST E;
    public CommandAST C1, C2; // C1 es el 'then', C2 es el 'else'.

    public IfCommandAST (ExpressionAST e, CommandAST c1, CommandAST c2) {
        this.E = e;
        this.C1 = c1;
        this.C2 = c2;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitIfCommandAST (this, arg);
    }
}