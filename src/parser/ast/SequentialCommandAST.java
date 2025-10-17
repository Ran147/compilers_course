package parser.ast;

// Representa una secuencia de comandos separados por punto y coma.
public class SequentialCommandAST extends CommandAST {
    public CommandAST C1, C2;

    public SequentialCommandAST (CommandAST c1, CommandAST c2) {
        this.C1 = c1;
        this.C2 = c2;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitSequentialCommandAST (this, arg);
    }
}

