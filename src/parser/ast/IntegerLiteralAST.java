package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa un número literal.
public class IntegerLiteralAST extends ExpressionAST {
    public Token num;

    public IntegerLiteralAST(Token num) {
        this.num = num;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitIntegerLiteralAST(this, arg);
    }
}

