package parser.ast;

// Representa la raíz del programa, que consiste en un único comando.
public class ProgramAST extends AST {
    public CommandAST C;

    public ProgramAST (CommandAST c) {
        this.C = c;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitProgramAST(this, arg);
    }
}

