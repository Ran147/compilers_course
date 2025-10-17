package parser;

import parser.ast.*;

/**
 * Implementación base del patrón Visitor.
 * Proporciona un recorrido predeterminado del árbol (visita todos los hijos de un nodo).
 * Se puede heredar de esta clase para crear visitantes específicos que solo
 * sobrescriban los métodos de los nodos que necesitan procesar.
 * * @param <T> El tipo de dato que devolverá cada método visit.
 */

public class AlphaCompilerBaseVisitorMANUAL <T> implements Visitor {
    /**
     * Visita los hijos de un nodo AST si no son nulos.
     * @param node El nodo AST cuyos hijos se visitarán.
     * @param arg Argumento que se pasa a través de la visita.
     */
    protected void visitChildren(AST node, Object arg) {
        if (node != null) {
            node.visit(this, arg);
        }
    }

    @Override
    public Object visitProgramAST(ProgramAST p, Object arg) {
        visitChildren(p.C, arg);
        return null;
    }

    @Override
    public Object visitAssignSCAST(AssignSCAST c, Object arg) {
        visitChildren(c.V, arg);
        visitChildren(c.E, arg);
        return null;
    }

    @Override
    public Object visitCallSCAST(CallSCAST c, Object arg) {
        // c.id es un Token, no un nodo AST, por lo que no se visita.
        visitChildren(c.E, arg);
        return null;
    }

    @Override
    public Object visitIfCommandAST(IfCommandAST c, Object arg) {
        visitChildren(c.E, arg);
        visitChildren(c.C1, arg);
        visitChildren(c.C2, arg);
        return null;
    }

    @Override
    public Object visitWhileCommandAST(WhileCommandAST c, Object arg) {
        visitChildren(c.E, arg);
        visitChildren(c.C, arg);
        return null;
    }

    @Override
    public Object visitLetCommandAST(LetCommandAST c, Object arg) {
        visitChildren(c.D, arg);
        visitChildren(c.C, arg);
        return null;
    }

    @Override
    public Object visitSequentialCommandAST(SequentialCommandAST c, Object arg) {
        visitChildren(c.C1, arg);
        visitChildren(c.C2, arg);
        return null;
    }

    @Override
    public Object visitConstDeclarationAST(ConstDeclarationAST d, Object arg) {
        // d.id es un Token.
        visitChildren(d.E, arg);
        return null;
    }

    @Override
    public Object visitVarDeclarationAST(VarDeclarationAST d, Object arg) {
        // d.id es un Token.
        visitChildren(d.T, arg);
        return null;
    }

    @Override
    public Object visitSequentialDeclarationAST(SequentialDeclarationAST d, Object arg) {
        visitChildren(d.D1, arg);
        visitChildren(d.D2, arg);
        return null;
    }

    @Override
    public Object visitBinaryExpressionAST(BinaryExpressionAST e, Object arg) {
        visitChildren(e.E1, arg);
        visitChildren(e.O, arg);
        visitChildren(e.E2, arg);
        return null;
    }

    @Override
    public Object visitVnameExpressionAST(VnameExpressionAST e, Object arg) {
        visitChildren(e.V, arg);
        return null;
    }

    @Override
    public Object visitIntegerLiteralAST(IntegerLiteralAST e, Object arg) {
        // Es un nodo hoja, no tiene hijos AST.
        return null;
    }

    @Override
    public Object visitTypeDenoterAST(TypeDenoterAST t, Object arg) {
        // Es un nodo hoja, no tiene hijos AST.
        return null;
    }

    @Override
    public Object visitVNameAST(VNameAST v, Object arg) {
        // Es un nodo hoja, no tiene hijos AST.
        return null;
    }

    @Override
    public Object visitOperatorAST(OperatorAST o, Object arg) {
        // Es un nodo hoja, no tiene hijos AST.
        return null;
    }
}
