package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa una llamada a un "comando" con un ID y una expresión como parámetro.
public class CallSCAST extends CommandAST {
    public Token id;
    public ExpressionAST E;

    public CallSCAST (Token id, ExpressionAST e) {
        this.id = id;
        this.E = e;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitCallSCAST (this, arg);
    }
}


