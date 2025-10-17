grammar AlphaCompiler;



//keywords
IF      : 'if'      ;
THEN    : 'then'    ;
ELSE    : 'else'    ;
WHILE   : 'while'   ;
DO      : 'do'      ;
LET     : 'let'     ;
IN      : 'in'      ;
BEGIN   : 'begin'   ;
END     : 'end'     ;
CONST   : 'const'   ;
VAR     : 'var'     ;
VOID    : 'void'    ;

//symbols
ASSIGN : ':=' ;
PIZQ : '(' ;
PDER : ')' ;
//symbols
PyCOMA      : ';';
VIR         : '~';
DOSPUNT     : ':';
SUM         : '+';
SUB         : '-';
MUL         : '*';
DIV         : '/';
MOD         : '%';
EQEQ        : '==';
NOTEQ       : '!=';
MENOR       : '<';
MAYOR       : '>';
MENOREQ     : '<=';
MAYOREQ     : '>=';
COMMA       : ',' ;

//other
ID      : '_'?LETTER(DIGIT|LETTER)* ;
NUM         : DIGIT+;
CHAR    :   '\''(LETTER|DIGIT)'\'' | '\'' '\\''n''\'';
BOOL    :   'true'|'false';


//fragments


fragment LETTER : 'a'..'z' | 'A'..'Z';
fragment DIGIT : '0'..'9' ;

//skip tokens
LINE_COMMENT: '//' .*? '\r'? '\n' -> skip ;
WS : [ \t\n\r]+ -> skip ;
//CON FORMATO DE CORCHETES [] NO HACE FALTA USAR COMILLAS


//Alpha Grammar
program             : singleCommand ;
command             : singleCommand (PyCOMA singleCommand)* ;
singleCommand
                        :
                        ident ASSIGN expression                                     #AssignSC
                        | methodCall                                      #CallSC
                        | IF expression THEN singleCommand (ELSE singleCommand)?   #IfSingleCommand
                        | WHILE expression DO singleCommand                        #WhileSingleCommand
                        | LET declaration IN singleCommand                         #LetSingleCommand
                        | BEGIN command END                                        #BeginEndSingleCommand;

declaration  : multipleDeclaration (PyCOMA multipleDeclaration)* ;
multipleDeclaration : singleDeclaration         #SingleMultipleDeclaration
        | methodDeclaration                     #MethodMultipleDeclaration
        ;
methodDeclaration : (VOID | typeDenoter) ident PIZQ argsDefinition? PDER singleCommand ;
argsDefinition :  ident DOSPUNT typeDenoter (COMMA ident DOSPUNT typeDenoter)* ;

singleDeclaration
                    :
        CONST ident VIR expression               #ConstDeclarationAST
    	| VAR ident DOSPUNT typeDenoter              #VarDeclarationAST;


typeDenoter         : ident ;

methodCall          : ident PIZQ argsList? PDER ;
argsList            : expression (COMMA expression)* ;

expression          : primaryExpression (operator primaryExpression)* ;
primaryExpression   : NUM                                                          #NumPrimaryExpressionAST
                    | CHAR                                                          #CharPrimaryExpression
                    | BOOL                                                          #BoolPrimaryExpression
                    | ident                                                           #IdPE
                    | PIZQ expression PDER                                        #GroupPrimaryExpressionAST
                    | methodCall                                                    #CallPrimaryExpression;

operator            : SUM | SUB | MUL | DIV | MOD | EQEQ | NOTEQ | MENOR | MAYOR | MENOREQ|MAYOREQ;

ident               : ID;