package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa un operador (+, -, *, etc.).
public class OperatorAST extends AST {
    public Token op;

    public OperatorAST(Token op) {
        this.op = op;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitOperatorAST(this, arg);
    }
}

