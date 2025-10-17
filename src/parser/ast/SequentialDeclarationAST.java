package parser.ast;

// Representa una secuencia de declaraciones separadas por punto y coma.
public class SequentialDeclarationAST extends DeclarationAST {
    public DeclarationAST D1, D2;

    public SequentialDeclarationAST(DeclarationAST d1, DeclarationAST d2) {
        this.D1 = d1;
        this.D2 = d2;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitSequentialDeclarationAST(this, arg);
    }
}

