package parser.ast;

// Hereda de 'Command', una clase base abstracta para todos los comandos.
public class AssignSCAST extends CommandAST {

    // En lugar de un 'Token', usamos un nodo 'VName'.
    // Esto representa el CONCEPTO de "nombre de variable" en el lado izquierdo.
    public VNameAST V;

    // La expresión en el lado derecho. Hereda de la clase base 'Expression'.
    public ExpressionAST E;

    public AssignSCAST (VNameAST v, ExpressionAST e) {
        this.V = v;
        this.E = e;
    }

    /**
     * Implementación del método 'visit' del patrón Visitor.
     * Cuando un visitante llega a este nodo, llama a su propio método
     * 'visitAssignSCAST', pasándose a sí mismo (this) como argumento.
     * Esto permite que el visitante maneje este tipo de nodo específicamente.
     */
    @Override
    public Object visit(Visitor v, Object arg) {
        return v.visitAssignSCAST(this, arg);
    }
}

