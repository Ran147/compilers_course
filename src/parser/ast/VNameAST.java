package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa un identificador de variable.
public class VNameAST extends AST {
    public Token id;

    public VNameAST(Token id) {
        this.id = id;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitVNameAST(this, arg);
    }
}

