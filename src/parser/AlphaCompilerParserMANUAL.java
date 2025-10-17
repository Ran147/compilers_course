package parser;

import generated.AlphaCompilerLexer;
import org.antlr.v4.runtime.Token;
import parser.ast.*;

import java.util.ArrayList;

public class AlphaCompilerParserMANUAL {
    private Token actualToken;
    private final AlphaCompilerLexer theLexer;
    private final ArrayList<String> errorList;

    public AlphaCompilerParserMANUAL(AlphaCompilerLexer theLexer) {
        this.theLexer = theLexer;
        this.actualToken = this.theLexer.nextToken();
        this.errorList = new ArrayList<>();
    }

    public ArrayList<String> getErrors() {
        return errorList;
    }

    private void accept(int expectedToken) {
        if (this.actualToken.getType() != expectedToken) {
            reportError("Invalid Token", expectedToken);
        }
        acceptIt();
    }

    private Token acceptIt() {
        Token currentToken = this.actualToken;
        this.actualToken = this.theLexer.nextToken();
        return currentToken;
    }

    private void reportError(String msg, int expectedToken) {
        this.errorList.add(
                "Parser error: " +
                        msg +
                        ", expected " +
                        theLexer.getVocabulary().getSymbolicName(expectedToken) +
                        " but found " +
                        theLexer.getVocabulary().getSymbolicName(this.actualToken.getType()) +
                        ". At (" +
                        this.actualToken.getLine() +
                        "," +
                        (this.actualToken.getCharPositionInLine() + 1) +
                        ")");
    }

    public ProgramAST parseProgram() {
        CommandAST cmd = parseCommand();
        return new ProgramAST(cmd);
    }

    private CommandAST parseCommand() {
        CommandAST c1 = parseSingleCommand();
        while (this.actualToken.getType() == AlphaCompilerLexer.PyCOMA) {
            acceptIt();
            CommandAST c2 = parseSingleCommand();
            c1 = new SequentialCommandAST(c1, c2);
        }
        return c1;
    }

    private CommandAST parseSingleCommand() {
        switch (this.actualToken.getType()) {
            case AlphaCompilerLexer.ID: {
                Token id = acceptIt();
                if (this.actualToken.getType() == AlphaCompilerLexer.ASSIGN) {
                    acceptIt();
                    ExpressionAST v = parseExpression();
                    return new AssignSCAST(new VNameAST(id), v);
                } else if (this.actualToken.getType() == AlphaCompilerLexer.PIZQ) {
                    acceptIt();
                    ExpressionAST e = parseExpression();
                    accept(AlphaCompilerLexer.PDER);
                    return new CallSCAST(id, e);
                } else {
                    reportError("Expected ':=' or '('.", AlphaCompilerLexer.ASSIGN);
                    return null;
                }
            }
            case AlphaCompilerLexer.IF: {
                acceptIt();
                ExpressionAST e = parseExpression();
                accept(AlphaCompilerLexer.THEN);
                CommandAST c1 = parseSingleCommand();
                accept(AlphaCompilerLexer.ELSE);
                CommandAST c2 = parseSingleCommand();
                return new IfCommandAST(e, c1, c2);
            }
            case AlphaCompilerLexer.WHILE: {
                acceptIt();
                ExpressionAST e = parseExpression();
                accept(AlphaCompilerLexer.DO);
                CommandAST c = parseSingleCommand();
                return new WhileCommandAST(e, c);
            }
            case AlphaCompilerLexer.LET: {
                acceptIt();
                DeclarationAST d = parseDeclaration();
                accept(AlphaCompilerLexer.IN);
                CommandAST c = parseSingleCommand();
                return new LetCommandAST(d, c);
            }
            case AlphaCompilerLexer.BEGIN: {
                acceptIt();
                CommandAST c = parseCommand();
                accept(AlphaCompilerLexer.END);
                return c;
            }
            default:
                reportError("Wrong Command Token. Expected ID, IF, WHILE, LET or BEGIN", AlphaCompilerLexer.ID);
                return null;
        }
    }

    private TypeDenoterAST parseTypeDenoter() {
        Token id = this.actualToken;
        accept(AlphaCompilerLexer.ID);
        return new TypeDenoterAST(id);
    }

    private DeclarationAST parseDeclaration() {
        DeclarationAST d1 = parseSingleDeclaration();
        while (this.actualToken.getType() == AlphaCompilerLexer.PyCOMA) {
            acceptIt();
            DeclarationAST d2 = parseSingleDeclaration();
            d1 = new SequentialDeclarationAST(d1, d2);
        }
        return d1;
    }

    private DeclarationAST parseSingleDeclaration() {
        switch (this.actualToken.getType()) {
            case AlphaCompilerLexer.CONST: {
                acceptIt();
                Token id = acceptIt();
                accept(AlphaCompilerLexer.VIR);
                ExpressionAST e = parseExpression();
                return new ConstDeclarationAST(id, e);
            }
            case AlphaCompilerLexer.VAR: {
                acceptIt();
                Token id = acceptIt();
                accept(AlphaCompilerLexer.DOSPUNT);
                TypeDenoterAST td = parseTypeDenoter();
                return new VarDeclarationAST(id, td);
            }
            default:
                reportError("Expected 'const' or 'var'", AlphaCompilerLexer.CONST);
                return null;
        }
    }

    private ExpressionAST parseExpression() {
        ExpressionAST e1 = parsePrimaryExpression();
        while (isOperator(this.actualToken.getType())) {
            OperatorAST op = parseOperator();
            ExpressionAST e2 = parsePrimaryExpression();
            e1 = new BinaryExpressionAST(e1, op, e2);
        }
        return e1;
    }

    private ExpressionAST parsePrimaryExpression() {
        switch (this.actualToken.getType()) {
            case AlphaCompilerLexer.NUM:
                return new IntegerLiteralAST(acceptIt());
            case AlphaCompilerLexer.ID:
                return new VnameExpressionAST(new VNameAST(acceptIt()));
            case AlphaCompilerLexer.PIZQ:
                acceptIt();
                ExpressionAST e = parseExpression();
                accept(AlphaCompilerLexer.PDER);
                return e;
            default:
                reportError("Expected NUM, ID or '('", AlphaCompilerLexer.NUM);
                acceptIt();
                return null;
        }
    }

    private OperatorAST parseOperator() {
        if (isOperator(this.actualToken.getType())) {
            return new OperatorAST(acceptIt());
        } else {
            reportError("Expected an operator", AlphaCompilerLexer.SUM);
            return null;
        }
    }

    private boolean isOperator(int tokenType) {
        return tokenType >= AlphaCompilerLexer.SUM && tokenType <= AlphaCompilerLexer.MAYOREQ;
    }
}
