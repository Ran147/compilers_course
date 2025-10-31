package checker;

import generated.AlphaCompilerBaseVisitor;
import generated.AlphaCompilerParser;
import org.antlr.v4.runtime.Token;

import java.util.ArrayList;
import java.util.LinkedList;

public class TypeChecker extends AlphaCompilerBaseVisitor<Object> {
    private final TablaSimbolos laTabla;
    private final ArrayList<String> errorList;

    public TypeChecker() {
        this.laTabla = new TablaSimbolos();
        this.errorList = new ArrayList<>();
    }

    // Overloaded method to provide more detailed error messages for type mismatches
    private void reportError(String errorMsg, Token offendingSymbol) {
        this.errorList.add("Type ERROR: - line "
                + offendingSymbol.getLine() + ": " + (offendingSymbol.getCharPositionInLine() + 1) + " " + errorMsg +
                " " + " (" + offendingSymbol.getText() + ")");
    }

    // NEW: Overloaded reportError for comparing two types
    private void reportError(String errorMsg, int t1, int t2, Token offendingSymbol) {
        this.errorList.add("TYPE ERROR - line " + offendingSymbol.getLine() + ": " + (offendingSymbol.getCharPositionInLine() + 1) + " " + errorMsg + " between " + parseType(t1) + " and " + parseType(t2));
    }

    // NEW: Helper method to convert type integers to strings for error messages
    private String parseType(int type) {
        switch (type) {
            case (0): return "int";
            case (1): return "char";
            case (2): return "bool";
            case (3): return "void";
            default: return "Type not recognized";
        }
    }

    // MODIFIED: Corrected the logic. It should return true if the list is NOT empty.
    public boolean hasErrors() {
        return !this.errorList.isEmpty();
    }

    @Override
    public Object visitProgram(AlphaCompilerParser.ProgramContext ctx) {
        // Start checking from the main command
        this.laTabla.openScope();
        visit(ctx.singleCommand());
        this.laTabla.closeScope();
        return null;
    }

    // In TypeChecker.java
    @Override
    public Object visitAssignSC(AlphaCompilerParser.AssignSCContext ctx) {
        Object exprTypeObj = visit(ctx.expression());
        // Check if the expression had an error
        if (exprTypeObj == null || (Integer) exprTypeObj == -1) {
            return null; // Stop checking this assignment if the expression is invalid
        }
        Integer exprType = (Integer) exprTypeObj;

        String varName = ctx.ident().getText();
        TablaSimbolos.Ident founded = this.laTabla.buscar(varName);

        if (founded != null) {
            if (founded.type != exprType) {
                reportError("Incompatible types", founded.type, exprType, ctx.ident().ID().getSymbol());
            }
        } else {
            reportError("Variable not declared", ctx.ident().ID().getSymbol());
        }
        return null;
    }

    @Override
    public Object visitLetSingleCommand(AlphaCompilerParser.LetSingleCommandContext ctx) {
        this.laTabla.openScope();
        visit(ctx.declaration());
        visit(ctx.singleCommand());
        this.laTabla.closeScope();
        return null;
    }

    // MODIFIED: Added logic to insert variables into the symbol table
    @Override
    public Object visitVarDeclarationAST(AlphaCompilerParser.VarDeclarationASTContext ctx) {
        Token idToken = (Token) visit(ctx.ident());

        // Check if the variable already exists in the current scope
        if (this.laTabla.buscarNivelActual(idToken.getText()) == null) {
            try {
                Integer type = (Integer) visit(ctx.typeDenoter());
                // Use the correct method name: insertVariable
                this.laTabla.insertVariable(idToken, type, false, ctx);
            } catch (TypeCheckException e) {
                // Error is already reported inside visitTypeDenoter
            }
        } else {
            reportError("Variable already defined in this scope", idToken);
        }
        return null;
    }

    // MODIFIED: Returns an integer representing the type
    @Override
    public Object visitTypeDenoter(AlphaCompilerParser.TypeDenoterContext ctx) {
        Token typeToken = (Token) visit(ctx.ident());
        String typeText = typeToken.getText();
        switch (typeText) {
            case ("int"): return 0;
            case ("char"): return 1;
            case ("bool"): return 2;
            case ("void"): return 3;
            default:
                reportError("Unknown type name", typeToken);
                throw new TypeCheckException();
        }
    }

    // MODIFIED: Added expression type checking logic
    @Override
    public Object visitExpression(AlphaCompilerParser.ExpressionContext ctx) {
        Integer type1 = (Integer) visit(ctx.primaryExpression(0));
        if (type1 == null) return -1; // Error type

        for (int i = 1; i < ctx.primaryExpression().size(); i++) {
            Token opToken = ctx.operator(i - 1).getStart();
            Integer type2 = (Integer) visit(ctx.primaryExpression(i));
            if (type2 == null) return -1; // Error type

            // Tarea Corta #2: Verificar tipos de operación
            // Por ahora, solo permitimos operaciones aritméticas entre enteros.
            String operator = opToken.getText();
            boolean isArithmetic = "+-*/%".contains(operator);

            if (isArithmetic) {
                if (type1 != 0 || type2 != 0) { // 0 es int
                    reportError("Arithmetic operator '" + operator + "' can only be applied to integers", type1, type2, opToken);
                    return -1; // Retorna un tipo de error
                }
                // El resultado de una operación aritmética es int
                type1 = 0;
            } else { // Para operadores lógicos/de comparación (==, !=, <, >)
                if (!type1.equals(type2)) {
                    reportError("Incompatible types for operator " + operator, type1, type2, opToken);
                    return -1; // Retorna un tipo de error
                }
                // El resultado de una comparación es siempre booleano
                type1 = 2; // 2 es bool
            }
        }
        return type1;
    }

    // MODIFIED: Return integer representing type
    @Override
    public Object visitNumPrimaryExpressionAST(AlphaCompilerParser.NumPrimaryExpressionASTContext ctx) {
        return 0; // Type int
    }

    @Override
    public Object visitCharPrimaryExpression(AlphaCompilerParser.CharPrimaryExpressionContext ctx) {
        return 1; // Type char
    }

    @Override
    public Object visitBoolPrimaryExpression(AlphaCompilerParser.BoolPrimaryExpressionContext ctx) {
        return 2; // Type bool
    }

    // MODIFIED: Look up variable type in the symbol table
    @Override
    public Object visitIdPE(AlphaCompilerParser.IdPEContext ctx) {
        Token idToken = (Token) visit(ctx.ident());
        String text = idToken.getText();

        // *** THIS IS THE NEW PART ***
        // Patch to handle boolean literals being misidentified as IDs.
        if (text.equals("true") || text.equals("false")) {
            return 2; // Return the 'bool' type (2)
        }

        TablaSimbolos.Ident founded = this.laTabla.buscar(text);
        if (founded != null) {
            return founded.type;
        } else {
            reportError("Variable not declared", idToken);
            return -1;
        }
    }

    @Override
    public Object visitGroupPrimaryExpressionAST(AlphaCompilerParser.GroupPrimaryExpressionASTContext ctx) {
        return visit(ctx.expression());
    }

    // MODIFIED: Returns the token itself
    @Override
    public Object visitIdent(AlphaCompilerParser.IdentContext ctx) {
        return ctx.ID().getSymbol();
    }

    //NEW IMPLEMENTATIONS
    @Override
    public Object visitIfSingleCommand(AlphaCompilerParser.IfSingleCommandContext ctx) {
        Integer conditionType = (Integer) visit(ctx.expression());

        // Tarea Corta #3: Verificar que la expresión del if sea booleana
        if (conditionType != 2) { // 2 es el tipo para bool
            reportError("If condition must be a boolean expression", ctx.expression().getStart());
        }

        // Visita los bloques 'then' y 'else' para seguir buscando errores dentro
        visit(ctx.singleCommand(0));
        if (ctx.singleCommand(1) != null) {
            visit(ctx.singleCommand(1));
        }
        return null;
    }
    @Override
    public Object visitWhileSingleCommand(AlphaCompilerParser.WhileSingleCommandContext ctx) {
        Integer conditionType = (Integer) visit(ctx.expression());

        // Tarea Corta #3: Verificar que la expresión del while sea booleana
        if (conditionType != 2) { // 2 es el tipo para bool
            reportError("While condition must be a boolean expression", ctx.expression().getStart());
        }

        // Visita el cuerpo del bucle
        visit(ctx.singleCommand());
        return null;
    }
    @Override
    public Object visitConstDeclarationAST(AlphaCompilerParser.ConstDeclarationASTContext ctx) {
        Token idToken = (Token) visit(ctx.ident());
        String varName = idToken.getText();

        if (this.laTabla.buscarNivelActual(varName) == null) {
            try {
                // Chequea el tipo de la expresión
                Integer exprType = (Integer) visit(ctx.expression());
                // Inserta la constante en la tabla de símbolos.
                // El 'true' indica que es una constante.
                this.laTabla.insertVariable(idToken, exprType, true, ctx);
            } catch (TypeCheckException e) {
                // El error ya fue reportado en un nivel inferior.
            }
        } else {
            reportError("Constant or variable already defined in this scope", idToken);
        }
        return null;
    }
    @Override
    // The NEW visitCallSC
    public Object visitCallSC(AlphaCompilerParser.CallSCContext ctx) {
        visit(ctx.methodCall()); // Delegate the work!
        return null;
    }
    @Override
    public Object visitMethodDeclaration(AlphaCompilerParser.MethodDeclarationContext ctx) {
        Token idToken = (Token) visit(ctx.ident());
        String methodName = idToken.getText();

        // Determine the return type of the method
        Integer returnType;
        if (ctx.typeDenoter() != null) {
            returnType = (Integer) visit(ctx.typeDenoter());
        } else {
            returnType = 3; // Type 3 is void
        }

        // This list will hold the types of the method's parameters
        LinkedList<Integer> paramTypes = new LinkedList<>();

        // Open a new scope for the method's parameters
        laTabla.openScope();

        if (ctx.argsDefinition() != null) {
            // Loop through all parameter declarations
            for (int i = 0; i < ctx.argsDefinition().ident().size(); i++) {
                Token paramId = (Token) visit(ctx.argsDefinition().ident(i));
                Integer paramType = (Integer) visit(ctx.argsDefinition().typeDenoter(i));
                paramTypes.add(paramType);

                // Add the parameter to the symbol table within the method's scope
                laTabla.insertVariable(paramId, paramType, false, ctx.argsDefinition());
            }
        }

        // Add the method itself to the parent scope's symbol table
        laTabla.closeScope(); // Temporarily close to add method to outer scope
        if (laTabla.buscarNivelActual(methodName) == null) {
            laTabla.insertMethod(idToken, returnType, paramTypes, ctx);
        } else {
            reportError("Method or variable already defined", idToken);
        }

        // Re-open scope to check the method body
        laTabla.openScope();
        // Re-declare parameters so they are available inside the method body
        if (ctx.argsDefinition() != null) {
            for (int i = 0; i < ctx.argsDefinition().ident().size(); i++) {
                Token paramId = (Token) visit(ctx.argsDefinition().ident(i));
                Integer paramType = (Integer) visit(ctx.argsDefinition().typeDenoter(i));
                laTabla.insertVariable(paramId, paramType, false, ctx.argsDefinition());
            }
        }

        // Check the method's body for errors
        visit(ctx.singleCommand());

        // Close the method's scope
        laTabla.closeScope();

        return null;
    }
    @Override
    public Object visitMethodCall(AlphaCompilerParser.MethodCallContext ctx) {
        Token idToken = (Token) visit(ctx.ident());
        String methodName = idToken.getText();
        TablaSimbolos.Ident founded = this.laTabla.buscar(methodName);

        if (founded == null) {
            reportError("Method not declared", idToken);
            return -1; // Error type
        }
        if (!(founded instanceof TablaSimbolos.MethodIdent)) {
            reportError(methodName + " is a variable, not a method", idToken);
            return -1; // Error type
        }

        TablaSimbolos.MethodIdent method = (TablaSimbolos.MethodIdent) founded;
        LinkedList<Integer> declaredParamTypes = method.params;
        int declaredParamCount = declaredParamTypes.size();
        int actualParamCount = (ctx.argsList() != null) ? ctx.argsList().expression().size() : 0;

        if (declaredParamCount != actualParamCount) {
            reportError("Method " + methodName + " expects " + declaredParamCount + " arguments, but received " + actualParamCount, idToken);
            return method.type;
        }

        if (ctx.argsList() != null) {
            for (int i = 0; i < actualParamCount; i++) {
                Object actualTypeObj = visit(ctx.argsList().expression(i));

                // *** THIS IS THE NEW PART ***
                // If the argument expression itself had an error, don't check its type.
                if (actualTypeObj == null || (Integer) actualTypeObj == -1) {
                    continue; // Skips to the next argument
                }

                Integer actualType = (Integer) actualTypeObj;
                Integer expectedType = declaredParamTypes.get(i);
                if (!actualType.equals(expectedType)) {
                    Token argToken = ctx.argsList().expression(i).getStart();
                    reportError("Incompatible type for argument " + (i + 1) + " in call to " + methodName, expectedType, actualType, argToken);
                }
            }
        }
        return method.type;
    }
    @Override
    public Object visitCallPrimaryExpression(AlphaCompilerParser.CallPrimaryExpressionContext ctx) {
        return visit(ctx.methodCall());
    }

    // MODIFIED: Better output message
    public String toString() {
        if (!hasErrors()) return "Compilation successful: 0 errors found.";
        StringBuilder builder = new StringBuilder();
        builder.append("Compilation failed with ").append(this.errorList.size()).append(" errors:\n");
        for (String s : this.errorList) {
            builder.append(String.format("%s\n", s));
        }
        return builder.toString();
    }
}