package parser.ast;

// Representa un bucle 'while'.
public class WhileCommandAST extends CommandAST {
    public ExpressionAST E;
    public CommandAST C;

    public WhileCommandAST(ExpressionAST e, CommandAST c) {
        this.E = e;
        this.C = c;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitWhileCommandAST(this, arg);
    }
}

