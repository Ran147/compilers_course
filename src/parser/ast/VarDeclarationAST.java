package parser.ast;

import org.antlr.v4.runtime.Token;

// Representa la declaración de una variable.
public class VarDeclarationAST extends DeclarationAST {
    public Token id;
    public TypeDenoterAST T;

    public VarDeclarationAST(Token id, TypeDenoterAST t) {
        this.id = id;
        this.T = t;
    }

    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitVarDeclarationAST(this, arg);
    }
}

