// Generated from C:/Users/Siroko147/Documents/Java_projects/AlphaCompilerTarea/AlphaCompiler/AlphaCompiler.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AlphaCompilerParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AlphaCompilerVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(AlphaCompilerParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#command}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommand(AlphaCompilerParser.CommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignSC}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignSC(AlphaCompilerParser.AssignSCContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallSC}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallSC(AlphaCompilerParser.CallSCContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfSingleCommand}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfSingleCommand(AlphaCompilerParser.IfSingleCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileSingleCommand}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileSingleCommand(AlphaCompilerParser.WhileSingleCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LetSingleCommand}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLetSingleCommand(AlphaCompilerParser.LetSingleCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BeginEndSingleCommand}
	 * labeled alternative in {@link AlphaCompilerParser#singleCommand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeginEndSingleCommand(AlphaCompilerParser.BeginEndSingleCommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(AlphaCompilerParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SingleMultipleDeclaration}
	 * labeled alternative in {@link AlphaCompilerParser#multipleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingleMultipleDeclaration(AlphaCompilerParser.SingleMultipleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodMultipleDeclaration}
	 * labeled alternative in {@link AlphaCompilerParser#multipleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodMultipleDeclaration(AlphaCompilerParser.MethodMultipleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(AlphaCompilerParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#argsDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgsDefinition(AlphaCompilerParser.ArgsDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstDeclarationAST}
	 * labeled alternative in {@link AlphaCompilerParser#singleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclarationAST(AlphaCompilerParser.ConstDeclarationASTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarDeclarationAST}
	 * labeled alternative in {@link AlphaCompilerParser#singleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDeclarationAST(AlphaCompilerParser.VarDeclarationASTContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#typeDenoter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeDenoter(AlphaCompilerParser.TypeDenoterContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(AlphaCompilerParser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#argsList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgsList(AlphaCompilerParser.ArgsListContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(AlphaCompilerParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumPrimaryExpressionAST}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumPrimaryExpressionAST(AlphaCompilerParser.NumPrimaryExpressionASTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CharPrimaryExpression}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCharPrimaryExpression(AlphaCompilerParser.CharPrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BoolPrimaryExpression}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolPrimaryExpression(AlphaCompilerParser.BoolPrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdPE}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdPE(AlphaCompilerParser.IdPEContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GroupPrimaryExpressionAST}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupPrimaryExpressionAST(AlphaCompilerParser.GroupPrimaryExpressionASTContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallPrimaryExpression}
	 * labeled alternative in {@link AlphaCompilerParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallPrimaryExpression(AlphaCompilerParser.CallPrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperator(AlphaCompilerParser.OperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link AlphaCompilerParser#ident}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdent(AlphaCompilerParser.IdentContext ctx);
}