package parser.ast;

/**
 * Clase base abstracta para todos los nodos del Árbol de Sintaxis Abstracto (AST).
 * Define el contrato que todos los nodos deben seguir, principalmente el método `visit`.
 */
public abstract class AST {
    /**
     * Acepta un visitante. Este es el núcleo del patrón de diseño Visitor,
     * que permite agregar nuevas operaciones a las clases del AST sin modificarlas.
     * @param v El visitante que recorrerá el nodo.
     * @param arg Un argumento genérico que puede ser pasado a través de la visita.
     * @return Un objeto que resulta de la visita (depende de la implementación del visitante).
     */
    public abstract Object visit(Visitor v, Object arg);
}

