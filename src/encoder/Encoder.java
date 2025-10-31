package encoder;

// arreglar los visitors, ver como se llaman aca, darselos a gemini, todo el codigo para que entienda.
public class Encoder {
    // 1. Poner el nombre del paquete en la PRIMERA LÍNEA
package encoder;

// 2. Importar todo lo necesario
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.HashMap;

// --- ¡IMPORTANTE! ---
// 3. Importa tu interfaz Visitor y las clases de tu AST
// Debes reemplazar 'parser.ast.Visitor' por el nombre de tu interfaz
// Debes reemplazar 'parser.ast.*' por la ruta a tus nodos
import parser.ast.Visitor;
import parser.ast.*; // Importa todos tus nodos: LetNode, AssignNode, etc.


    // 4. Haz que tu clase implemente tu interfaz Visitor
    public class Encoder implements Visitor { // O como se llame tu interfaz

        // 5. Pega aquí TODAS las variables que te di
        private PrintWriter fileWriter;
        private HashMap<String, Integer> variableMap;
        private int localVariableIndex;
        private int labelIndex;

        // 6. Pega aquí el MÉTODO PRINCIPAL 'encode' que te di
        public void encode(LetNode mainNode, String outputFileName) { // <-- ¡ADAPTA ESTO!
            // ... (todo el código del 'try-catch' va aquí)
        }

        // 7. Pega el método 'getNewLabel'
        private String getNewLabel() {
            // ... (código va aquí)
        }

        // 8. Pega TODOS los métodos 'visit' que te di
        //    (visitLet, visitAssign, visitPrint, visitIf, etc.)

        // --- ¡ADAPTACIÓN CRUCIAL! ---
        // Debes asegurarte de que los nombres de los nodos y
        // los métodos 'visit' coincidan con los de tu proyecto.
        //
        // Ejemplo: Si en 'src/parser/ast' tu nodo 'if' se llama 'IfStatementNode'
        // y tu interfaz visitor lo llama 'visitIfStatement', DEBES cambiar
        // mi 'public Object visitIf(IfNode node)' por
        // 'public Object visitIfStatement(IfStatementNode node)'
        //
        // Mira tus clases 'FirstVisitor' y 'TypeChecker'
        // para ver cómo se llaman los métodos 'visit' correctamente.

        @Override
        public Object visitLet(LetNode node) { // <-- ADAPTA ESTE NOMBRE
            // ... (todo el código del boilerplate va aquí)
            return null;
        }

        @Override
        public Object visitAssign(AssignNode node) { // <-- ADAPTA ESTE NOMBRE
            // ... (todo el código de stloc va aquí)
            return null;
        }

        // ... etc. para todos los demás métodos visit ...
    }
}
