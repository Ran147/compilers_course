package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa el nombre de un tipo.
public class TypeDenoterAST extends AST {
    public Token id;

    public TypeDenoterAST(Token id) {
        this.id = id;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitTypeDenoterAST(this, arg);
    }
}

