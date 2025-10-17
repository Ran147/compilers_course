package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa la declaración de una constante.
public class ConstDeclarationAST extends DeclarationAST {
    public Token id;
    public ExpressionAST E;

    public ConstDeclarationAST(Token id, ExpressionAST e) {
        this.id = id;
        this.E = e;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitConstDeclarationAST(this, arg);
    }
}

