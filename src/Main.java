import checker.FirstVisitor;
import checker.SecondVisitor;
import generated.AlphaCompilerLexer;
import generated.AlphaCompilerParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.AlphaCompilerParserMANUAL;
import parser.Printer;
import parser.ast.ProgramAST;
import checker.TypeChecker; // <-- Add this line

import java.io.IOException;

// agregar lo del main del error listener del profe
public class Main {
    public static void main(String[] args) {
        // 0. Se inicia variable a usar
        CharStream archivo;
        AlphaCompilerLexer lexer;
        try {
            //****** BLOQUE PARA PARSER MANUAL ******
            //1. Lee el código fuente del archivo.
           // archivo = CharStreams.fromFileName("C:\\Users\\Siroko147\\Documents\\Java_projects\\AlphaCompilerTarea\\AlphaCompiler\\test.txt");
            // 2. Crea el lexer de ANTLR (reutilizado para el parser manual).
           // lexer = new AlphaCompilerLexer(archivo);
            // 3. El parser manual analiza el código y construye nuestro AST custom.
            //AlphaCompilerParserMANUAL parserManual = new AlphaCompilerParserMANUAL(lexer);
           // ProgramAST ast = parserManual.parseProgram();
            // 4. Imprime el AST custom utilizando nuestro Visitor Printer.
            //System.out.println("--- Ejecutando Parser Manual ---\n\n--- AST (Manual) ---");
            //Printer printer = new Printer();
            //ast.visit(printer, null);

            // --- BLOQUE PARA PARSER AUTOMÁTICO (ANTLR) ---
            //1. Lee el código fuente del archivo.
            archivo = CharStreams.fromFileName("C:\\Users\\Siroko147\\Documents\\Java_projects\\AlphaCompilerTarea\\AlphaCompiler\\test.txt");
            // 2. Crea el lexer
            lexer = new AlphaCompilerLexer(archivo);
            // 3. Crea el stream de tokens a partir del lexer.
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            // 4. Crea el parser de ANTLR
            AlphaCompilerParser parser = new AlphaCompilerParser(tokens);

            // 5. Genera el ParseTree (árbol de parseo) de ANTLR.
            ParseTree elArbol = parser.program();

            // 6. *** NUEVO: Ejecuta el TypeChecker ***
            System.out.println("\n--- Running Type Checker ---");
            TypeChecker typeChecker = new TypeChecker();
            typeChecker.visit(elArbol);

            // 7. Imprime los errores encontrados por el TypeChecker
            System.out.println(typeChecker.toString());


            System.out.println("-------------------------------------------------------------\nFin de la compilación!");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("Error durante el parsing: " + e.getMessage());
        }
    }
}