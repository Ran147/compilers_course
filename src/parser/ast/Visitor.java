package parser.ast;

public interface Visitor {
    Object visitProgramAST(ProgramAST p, Object arg);
    Object visitAssignSCAST(AssignSCAST c, Object arg);
    Object visitCallSCAST(CallSCAST c, Object arg);
    Object visitIfCommandAST(IfCommandAST c, Object arg);
    Object visitWhileCommandAST(WhileCommandAST c, Object arg);
    Object visitLetCommandAST(LetCommandAST c, Object arg);
    Object visitSequentialCommandAST(SequentialCommandAST c, Object arg);
    Object visitConstDeclarationAST(ConstDeclarationAST d, Object arg);
    Object visitVarDeclarationAST(VarDeclarationAST d, Object arg);
    Object visitSequentialDeclarationAST(SequentialDeclarationAST d, Object arg);
    Object visitBinaryExpressionAST(BinaryExpressionAST e, Object arg);
    Object visitVnameExpressionAST(VnameExpressionAST e, Object arg);
    Object visitIntegerLiteralAST(IntegerLiteralAST e, Object arg);
    Object visitTypeDenoterAST(TypeDenoterAST t, Object arg);
    Object visitVNameAST(VNameAST v, Object arg);
    Object visitOperatorAST(OperatorAST o, Object arg);
}

