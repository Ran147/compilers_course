package parser.ast;

// Representa un bloque 'let' que introduce declaraciones locales.
public class LetCommandAST extends CommandAST {
    public DeclarationAST D;
    public CommandAST C;

    public LetCommandAST (DeclarationAST d, CommandAST c) {
        this.D = d;
        this.C = c;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitLetCommandAST (this, arg);
    }
}

