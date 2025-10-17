// Generated from C:/Users/Siroko147/Documents/Java_projects/AlphaCompilerTarea/AlphaCompiler/AlphaCompiler.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class AlphaCompilerParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IF=1, THEN=2, ELSE=3, WHILE=4, DO=5, LET=6, IN=7, BEGIN=8, END=9, CONST=10, 
		VAR=11, VOID=12, ASSIGN=13, PIZQ=14, PDER=15, PyCOMA=16, VIR=17, DOSPUNT=18, 
		SUM=19, SUB=20, MUL=21, DIV=22, MOD=23, EQEQ=24, NOTEQ=25, MENOR=26, MAYOR=27, 
		MENOREQ=28, MAYOREQ=29, COMMA=30, ID=31, NUM=32, CHAR=33, BOOL=34, LINE_COMMENT=35, 
		WS=36;
	public static final int
		RULE_program = 0, RULE_command = 1, RULE_singleCommand = 2, RULE_declaration = 3, 
		RULE_multipleDeclaration = 4, RULE_methodDeclaration = 5, RULE_argsDefinition = 6, 
		RULE_singleDeclaration = 7, RULE_typeDenoter = 8, RULE_methodCall = 9, 
		RULE_argsList = 10, RULE_expression = 11, RULE_primaryExpression = 12, 
		RULE_operator = 13, RULE_ident = 14;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "command", "singleCommand", "declaration", "multipleDeclaration", 
			"methodDeclaration", "argsDefinition", "singleDeclaration", "typeDenoter", 
			"methodCall", "argsList", "expression", "primaryExpression", "operator", 
			"ident"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'if'", "'then'", "'else'", "'while'", "'do'", "'let'", "'in'", 
			"'begin'", "'end'", "'const'", "'var'", "'void'", "':='", "'('", "')'", 
			"';'", "'~'", "':'", "'+'", "'-'", "'*'", "'/'", "'%'", "'=='", "'!='", 
			"'<'", "'>'", "'<='", "'>='", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IF", "THEN", "ELSE", "WHILE", "DO", "LET", "IN", "BEGIN", "END", 
			"CONST", "VAR", "VOID", "ASSIGN", "PIZQ", "PDER", "PyCOMA", "VIR", "DOSPUNT", 
			"SUM", "SUB", "MUL", "DIV", "MOD", "EQEQ", "NOTEQ", "MENOR", "MAYOR", 
			"MENOREQ", "MAYOREQ", "COMMA", "ID", "NUM", "CHAR", "BOOL", "LINE_COMMENT", 
			"WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "AlphaCompiler.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AlphaCompilerParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public SingleCommandContext singleCommand() {
			return getRuleContext(SingleCommandContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(30);
			singleCommand();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommandContext extends ParserRuleContext {
		public List<SingleCommandContext> singleCommand() {
			return getRuleContexts(SingleCommandContext.class);
		}
		public SingleCommandContext singleCommand(int i) {
			return getRuleContext(SingleCommandContext.class,i);
		}
		public List<TerminalNode> PyCOMA() { return getTokens(AlphaCompilerParser.PyCOMA); }
		public TerminalNode PyCOMA(int i) {
			return getToken(AlphaCompilerParser.PyCOMA, i);
		}
		public CommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_command; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitCommand(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandContext command() throws RecognitionException {
		CommandContext _localctx = new CommandContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_command);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			singleCommand();
			setState(37);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PyCOMA) {
				{
				{
				setState(33);
				match(PyCOMA);
				setState(34);
				singleCommand();
				}
				}
				setState(39);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SingleCommandContext extends ParserRuleContext {
		public SingleCommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_singleCommand; }
	 
		public SingleCommandContext() { }
		public void copyFrom(SingleCommandContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallSCContext extends SingleCommandContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public CallSCContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitCallSC(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BeginEndSingleCommandContext extends SingleCommandContext {
		public TerminalNode BEGIN() { return getToken(AlphaCompilerParser.BEGIN, 0); }
		public CommandContext command() {
			return getRuleContext(CommandContext.class,0);
		}
		public TerminalNode END() { return getToken(AlphaCompilerParser.END, 0); }
		public BeginEndSingleCommandContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitBeginEndSingleCommand(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AssignSCContext extends SingleCommandContext {
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(AlphaCompilerParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssignSCContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitAssignSC(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LetSingleCommandContext extends SingleCommandContext {
		public TerminalNode LET() { return getToken(AlphaCompilerParser.LET, 0); }
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public TerminalNode IN() { return getToken(AlphaCompilerParser.IN, 0); }
		public SingleCommandContext singleCommand() {
			return getRuleContext(SingleCommandContext.class,0);
		}
		public LetSingleCommandContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitLetSingleCommand(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfSingleCommandContext extends SingleCommandContext {
		public TerminalNode IF() { return getToken(AlphaCompilerParser.IF, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode THEN() { return getToken(AlphaCompilerParser.THEN, 0); }
		public List<SingleCommandContext> singleCommand() {
			return getRuleContexts(SingleCommandContext.class);
		}
		public SingleCommandContext singleCommand(int i) {
			return getRuleContext(SingleCommandContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(AlphaCompilerParser.ELSE, 0); }
		public IfSingleCommandContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitIfSingleCommand(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileSingleCommandContext extends SingleCommandContext {
		public TerminalNode WHILE() { return getToken(AlphaCompilerParser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode DO() { return getToken(AlphaCompilerParser.DO, 0); }
		public SingleCommandContext singleCommand() {
			return getRuleContext(SingleCommandContext.class,0);
		}
		public WhileSingleCommandContext(SingleCommandContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitWhileSingleCommand(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SingleCommandContext singleCommand() throws RecognitionException {
		SingleCommandContext _localctx = new SingleCommandContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_singleCommand);
		try {
			setState(67);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				_localctx = new AssignSCContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(40);
				ident();
				setState(41);
				match(ASSIGN);
				setState(42);
				expression();
				}
				break;
			case 2:
				_localctx = new CallSCContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(44);
				methodCall();
				}
				break;
			case 3:
				_localctx = new IfSingleCommandContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(45);
				match(IF);
				setState(46);
				expression();
				setState(47);
				match(THEN);
				setState(48);
				singleCommand();
				setState(51);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
				case 1:
					{
					setState(49);
					match(ELSE);
					setState(50);
					singleCommand();
					}
					break;
				}
				}
				break;
			case 4:
				_localctx = new WhileSingleCommandContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(53);
				match(WHILE);
				setState(54);
				expression();
				setState(55);
				match(DO);
				setState(56);
				singleCommand();
				}
				break;
			case 5:
				_localctx = new LetSingleCommandContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(58);
				match(LET);
				setState(59);
				declaration();
				setState(60);
				match(IN);
				setState(61);
				singleCommand();
				}
				break;
			case 6:
				_localctx = new BeginEndSingleCommandContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(63);
				match(BEGIN);
				setState(64);
				command();
				setState(65);
				match(END);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public List<MultipleDeclarationContext> multipleDeclaration() {
			return getRuleContexts(MultipleDeclarationContext.class);
		}
		public MultipleDeclarationContext multipleDeclaration(int i) {
			return getRuleContext(MultipleDeclarationContext.class,i);
		}
		public List<TerminalNode> PyCOMA() { return getTokens(AlphaCompilerParser.PyCOMA); }
		public TerminalNode PyCOMA(int i) {
			return getToken(AlphaCompilerParser.PyCOMA, i);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_declaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			multipleDeclaration();
			setState(74);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PyCOMA) {
				{
				{
				setState(70);
				match(PyCOMA);
				setState(71);
				multipleDeclaration();
				}
				}
				setState(76);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultipleDeclarationContext extends ParserRuleContext {
		public MultipleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multipleDeclaration; }
	 
		public MultipleDeclarationContext() { }
		public void copyFrom(MultipleDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodMultipleDeclarationContext extends MultipleDeclarationContext {
		public MethodDeclarationContext methodDeclaration() {
			return getRuleContext(MethodDeclarationContext.class,0);
		}
		public MethodMultipleDeclarationContext(MultipleDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitMethodMultipleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SingleMultipleDeclarationContext extends MultipleDeclarationContext {
		public SingleDeclarationContext singleDeclaration() {
			return getRuleContext(SingleDeclarationContext.class,0);
		}
		public SingleMultipleDeclarationContext(MultipleDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitSingleMultipleDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultipleDeclarationContext multipleDeclaration() throws RecognitionException {
		MultipleDeclarationContext _localctx = new MultipleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_multipleDeclaration);
		try {
			setState(79);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
			case VAR:
				_localctx = new SingleMultipleDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(77);
				singleDeclaration();
				}
				break;
			case VOID:
			case ID:
				_localctx = new MethodMultipleDeclarationContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(78);
				methodDeclaration();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDeclarationContext extends ParserRuleContext {
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TerminalNode PIZQ() { return getToken(AlphaCompilerParser.PIZQ, 0); }
		public TerminalNode PDER() { return getToken(AlphaCompilerParser.PDER, 0); }
		public SingleCommandContext singleCommand() {
			return getRuleContext(SingleCommandContext.class,0);
		}
		public TerminalNode VOID() { return getToken(AlphaCompilerParser.VOID, 0); }
		public TypeDenoterContext typeDenoter() {
			return getRuleContext(TypeDenoterContext.class,0);
		}
		public ArgsDefinitionContext argsDefinition() {
			return getRuleContext(ArgsDefinitionContext.class,0);
		}
		public MethodDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDeclaration; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitMethodDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDeclarationContext methodDeclaration() throws RecognitionException {
		MethodDeclarationContext _localctx = new MethodDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_methodDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VOID:
				{
				setState(81);
				match(VOID);
				}
				break;
			case ID:
				{
				setState(82);
				typeDenoter();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(85);
			ident();
			setState(86);
			match(PIZQ);
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(87);
				argsDefinition();
				}
			}

			setState(90);
			match(PDER);
			setState(91);
			singleCommand();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgsDefinitionContext extends ParserRuleContext {
		public List<IdentContext> ident() {
			return getRuleContexts(IdentContext.class);
		}
		public IdentContext ident(int i) {
			return getRuleContext(IdentContext.class,i);
		}
		public List<TerminalNode> DOSPUNT() { return getTokens(AlphaCompilerParser.DOSPUNT); }
		public TerminalNode DOSPUNT(int i) {
			return getToken(AlphaCompilerParser.DOSPUNT, i);
		}
		public List<TypeDenoterContext> typeDenoter() {
			return getRuleContexts(TypeDenoterContext.class);
		}
		public TypeDenoterContext typeDenoter(int i) {
			return getRuleContext(TypeDenoterContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AlphaCompilerParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AlphaCompilerParser.COMMA, i);
		}
		public ArgsDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argsDefinition; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitArgsDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgsDefinitionContext argsDefinition() throws RecognitionException {
		ArgsDefinitionContext _localctx = new ArgsDefinitionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_argsDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			ident();
			setState(94);
			match(DOSPUNT);
			setState(95);
			typeDenoter();
			setState(103);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(96);
				match(COMMA);
				setState(97);
				ident();
				setState(98);
				match(DOSPUNT);
				setState(99);
				typeDenoter();
				}
				}
				setState(105);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SingleDeclarationContext extends ParserRuleContext {
		public SingleDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_singleDeclaration; }
	 
		public SingleDeclarationContext() { }
		public void copyFrom(SingleDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclarationASTContext extends SingleDeclarationContext {
		public TerminalNode CONST() { return getToken(AlphaCompilerParser.CONST, 0); }
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TerminalNode VIR() { return getToken(AlphaCompilerParser.VIR, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ConstDeclarationASTContext(SingleDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitConstDeclarationAST(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarDeclarationASTContext extends SingleDeclarationContext {
		public TerminalNode VAR() { return getToken(AlphaCompilerParser.VAR, 0); }
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TerminalNode DOSPUNT() { return getToken(AlphaCompilerParser.DOSPUNT, 0); }
		public TypeDenoterContext typeDenoter() {
			return getRuleContext(TypeDenoterContext.class,0);
		}
		public VarDeclarationASTContext(SingleDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitVarDeclarationAST(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SingleDeclarationContext singleDeclaration() throws RecognitionException {
		SingleDeclarationContext _localctx = new SingleDeclarationContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_singleDeclaration);
		try {
			setState(116);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONST:
				_localctx = new ConstDeclarationASTContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				match(CONST);
				setState(107);
				ident();
				setState(108);
				match(VIR);
				setState(109);
				expression();
				}
				break;
			case VAR:
				_localctx = new VarDeclarationASTContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(111);
				match(VAR);
				setState(112);
				ident();
				setState(113);
				match(DOSPUNT);
				setState(114);
				typeDenoter();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeDenoterContext extends ParserRuleContext {
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TypeDenoterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeDenoter; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitTypeDenoter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeDenoterContext typeDenoter() throws RecognitionException {
		TypeDenoterContext _localctx = new TypeDenoterContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_typeDenoter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			ident();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallContext extends ParserRuleContext {
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public TerminalNode PIZQ() { return getToken(AlphaCompilerParser.PIZQ, 0); }
		public TerminalNode PDER() { return getToken(AlphaCompilerParser.PDER, 0); }
		public ArgsListContext argsList() {
			return getRuleContext(ArgsListContext.class,0);
		}
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitMethodCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_methodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			ident();
			setState(121);
			match(PIZQ);
			setState(123);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 32212271104L) != 0)) {
				{
				setState(122);
				argsList();
				}
			}

			setState(125);
			match(PDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgsListContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AlphaCompilerParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AlphaCompilerParser.COMMA, i);
		}
		public ArgsListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argsList; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitArgsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgsListContext argsList() throws RecognitionException {
		ArgsListContext _localctx = new ArgsListContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_argsList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(127);
			expression();
			setState(132);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(128);
				match(COMMA);
				setState(129);
				expression();
				}
				}
				setState(134);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public List<PrimaryExpressionContext> primaryExpression() {
			return getRuleContexts(PrimaryExpressionContext.class);
		}
		public PrimaryExpressionContext primaryExpression(int i) {
			return getRuleContext(PrimaryExpressionContext.class,i);
		}
		public List<OperatorContext> operator() {
			return getRuleContexts(OperatorContext.class);
		}
		public OperatorContext operator(int i) {
			return getRuleContext(OperatorContext.class,i);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_expression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			primaryExpression();
			setState(141);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1073217536L) != 0)) {
				{
				{
				setState(136);
				operator();
				setState(137);
				primaryExpression();
				}
				}
				setState(143);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
	 
		public PrimaryExpressionContext() { }
		public void copyFrom(PrimaryExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumPrimaryExpressionASTContext extends PrimaryExpressionContext {
		public TerminalNode NUM() { return getToken(AlphaCompilerParser.NUM, 0); }
		public NumPrimaryExpressionASTContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitNumPrimaryExpressionAST(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdPEContext extends PrimaryExpressionContext {
		public IdentContext ident() {
			return getRuleContext(IdentContext.class,0);
		}
		public IdPEContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitIdPE(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GroupPrimaryExpressionASTContext extends PrimaryExpressionContext {
		public TerminalNode PIZQ() { return getToken(AlphaCompilerParser.PIZQ, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode PDER() { return getToken(AlphaCompilerParser.PDER, 0); }
		public GroupPrimaryExpressionASTContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitGroupPrimaryExpressionAST(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BoolPrimaryExpressionContext extends PrimaryExpressionContext {
		public TerminalNode BOOL() { return getToken(AlphaCompilerParser.BOOL, 0); }
		public BoolPrimaryExpressionContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitBoolPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CallPrimaryExpressionContext extends PrimaryExpressionContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public CallPrimaryExpressionContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitCallPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CharPrimaryExpressionContext extends PrimaryExpressionContext {
		public TerminalNode CHAR() { return getToken(AlphaCompilerParser.CHAR, 0); }
		public CharPrimaryExpressionContext(PrimaryExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitCharPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_primaryExpression);
		try {
			setState(153);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				_localctx = new NumPrimaryExpressionASTContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(144);
				match(NUM);
				}
				break;
			case 2:
				_localctx = new CharPrimaryExpressionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(145);
				match(CHAR);
				}
				break;
			case 3:
				_localctx = new BoolPrimaryExpressionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(146);
				match(BOOL);
				}
				break;
			case 4:
				_localctx = new IdPEContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(147);
				ident();
				}
				break;
			case 5:
				_localctx = new GroupPrimaryExpressionASTContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(148);
				match(PIZQ);
				setState(149);
				expression();
				setState(150);
				match(PDER);
				}
				break;
			case 6:
				_localctx = new CallPrimaryExpressionContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(152);
				methodCall();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperatorContext extends ParserRuleContext {
		public TerminalNode SUM() { return getToken(AlphaCompilerParser.SUM, 0); }
		public TerminalNode SUB() { return getToken(AlphaCompilerParser.SUB, 0); }
		public TerminalNode MUL() { return getToken(AlphaCompilerParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(AlphaCompilerParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(AlphaCompilerParser.MOD, 0); }
		public TerminalNode EQEQ() { return getToken(AlphaCompilerParser.EQEQ, 0); }
		public TerminalNode NOTEQ() { return getToken(AlphaCompilerParser.NOTEQ, 0); }
		public TerminalNode MENOR() { return getToken(AlphaCompilerParser.MENOR, 0); }
		public TerminalNode MAYOR() { return getToken(AlphaCompilerParser.MAYOR, 0); }
		public TerminalNode MENOREQ() { return getToken(AlphaCompilerParser.MENOREQ, 0); }
		public TerminalNode MAYOREQ() { return getToken(AlphaCompilerParser.MAYOREQ, 0); }
		public OperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operator; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperatorContext operator() throws RecognitionException {
		OperatorContext _localctx = new OperatorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_operator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1073217536L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(AlphaCompilerParser.ID, 0); }
		public IdentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ident; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AlphaCompilerVisitor ) return ((AlphaCompilerVisitor<? extends T>)visitor).visitIdent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentContext ident() throws RecognitionException {
		IdentContext _localctx = new IdentContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_ident);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(157);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001$\u00a0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001$\b\u0001\n\u0001\f\u0001"+
		"\'\t\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0003\u00024\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002D\b\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003I\b\u0003\n\u0003\f\u0003"+
		"L\t\u0003\u0001\u0004\u0001\u0004\u0003\u0004P\b\u0004\u0001\u0005\u0001"+
		"\u0005\u0003\u0005T\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003"+
		"\u0005Y\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006f\b\u0006\n\u0006\f\u0006i\t\u0006\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007u\b\u0007\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0003\t|\b\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0005\n\u0083\b\n\n\n\f\n\u0086\t\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0005\u000b\u008c\b\u000b\n\u000b\f\u000b\u008f\t\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003"+
		"\f\u009a\b\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0000"+
		"\u0000\u000f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u0000\u0001\u0001\u0000\u0013\u001d\u00a5\u0000\u001e"+
		"\u0001\u0000\u0000\u0000\u0002 \u0001\u0000\u0000\u0000\u0004C\u0001\u0000"+
		"\u0000\u0000\u0006E\u0001\u0000\u0000\u0000\bO\u0001\u0000\u0000\u0000"+
		"\nS\u0001\u0000\u0000\u0000\f]\u0001\u0000\u0000\u0000\u000et\u0001\u0000"+
		"\u0000\u0000\u0010v\u0001\u0000\u0000\u0000\u0012x\u0001\u0000\u0000\u0000"+
		"\u0014\u007f\u0001\u0000\u0000\u0000\u0016\u0087\u0001\u0000\u0000\u0000"+
		"\u0018\u0099\u0001\u0000\u0000\u0000\u001a\u009b\u0001\u0000\u0000\u0000"+
		"\u001c\u009d\u0001\u0000\u0000\u0000\u001e\u001f\u0003\u0004\u0002\u0000"+
		"\u001f\u0001\u0001\u0000\u0000\u0000 %\u0003\u0004\u0002\u0000!\"\u0005"+
		"\u0010\u0000\u0000\"$\u0003\u0004\u0002\u0000#!\u0001\u0000\u0000\u0000"+
		"$\'\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000%&\u0001\u0000\u0000"+
		"\u0000&\u0003\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000()\u0003"+
		"\u001c\u000e\u0000)*\u0005\r\u0000\u0000*+\u0003\u0016\u000b\u0000+D\u0001"+
		"\u0000\u0000\u0000,D\u0003\u0012\t\u0000-.\u0005\u0001\u0000\u0000./\u0003"+
		"\u0016\u000b\u0000/0\u0005\u0002\u0000\u000003\u0003\u0004\u0002\u0000"+
		"12\u0005\u0003\u0000\u000024\u0003\u0004\u0002\u000031\u0001\u0000\u0000"+
		"\u000034\u0001\u0000\u0000\u00004D\u0001\u0000\u0000\u000056\u0005\u0004"+
		"\u0000\u000067\u0003\u0016\u000b\u000078\u0005\u0005\u0000\u000089\u0003"+
		"\u0004\u0002\u00009D\u0001\u0000\u0000\u0000:;\u0005\u0006\u0000\u0000"+
		";<\u0003\u0006\u0003\u0000<=\u0005\u0007\u0000\u0000=>\u0003\u0004\u0002"+
		"\u0000>D\u0001\u0000\u0000\u0000?@\u0005\b\u0000\u0000@A\u0003\u0002\u0001"+
		"\u0000AB\u0005\t\u0000\u0000BD\u0001\u0000\u0000\u0000C(\u0001\u0000\u0000"+
		"\u0000C,\u0001\u0000\u0000\u0000C-\u0001\u0000\u0000\u0000C5\u0001\u0000"+
		"\u0000\u0000C:\u0001\u0000\u0000\u0000C?\u0001\u0000\u0000\u0000D\u0005"+
		"\u0001\u0000\u0000\u0000EJ\u0003\b\u0004\u0000FG\u0005\u0010\u0000\u0000"+
		"GI\u0003\b\u0004\u0000HF\u0001\u0000\u0000\u0000IL\u0001\u0000\u0000\u0000"+
		"JH\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000K\u0007\u0001\u0000"+
		"\u0000\u0000LJ\u0001\u0000\u0000\u0000MP\u0003\u000e\u0007\u0000NP\u0003"+
		"\n\u0005\u0000OM\u0001\u0000\u0000\u0000ON\u0001\u0000\u0000\u0000P\t"+
		"\u0001\u0000\u0000\u0000QT\u0005\f\u0000\u0000RT\u0003\u0010\b\u0000S"+
		"Q\u0001\u0000\u0000\u0000SR\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000"+
		"\u0000UV\u0003\u001c\u000e\u0000VX\u0005\u000e\u0000\u0000WY\u0003\f\u0006"+
		"\u0000XW\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000YZ\u0001\u0000"+
		"\u0000\u0000Z[\u0005\u000f\u0000\u0000[\\\u0003\u0004\u0002\u0000\\\u000b"+
		"\u0001\u0000\u0000\u0000]^\u0003\u001c\u000e\u0000^_\u0005\u0012\u0000"+
		"\u0000_g\u0003\u0010\b\u0000`a\u0005\u001e\u0000\u0000ab\u0003\u001c\u000e"+
		"\u0000bc\u0005\u0012\u0000\u0000cd\u0003\u0010\b\u0000df\u0001\u0000\u0000"+
		"\u0000e`\u0001\u0000\u0000\u0000fi\u0001\u0000\u0000\u0000ge\u0001\u0000"+
		"\u0000\u0000gh\u0001\u0000\u0000\u0000h\r\u0001\u0000\u0000\u0000ig\u0001"+
		"\u0000\u0000\u0000jk\u0005\n\u0000\u0000kl\u0003\u001c\u000e\u0000lm\u0005"+
		"\u0011\u0000\u0000mn\u0003\u0016\u000b\u0000nu\u0001\u0000\u0000\u0000"+
		"op\u0005\u000b\u0000\u0000pq\u0003\u001c\u000e\u0000qr\u0005\u0012\u0000"+
		"\u0000rs\u0003\u0010\b\u0000su\u0001\u0000\u0000\u0000tj\u0001\u0000\u0000"+
		"\u0000to\u0001\u0000\u0000\u0000u\u000f\u0001\u0000\u0000\u0000vw\u0003"+
		"\u001c\u000e\u0000w\u0011\u0001\u0000\u0000\u0000xy\u0003\u001c\u000e"+
		"\u0000y{\u0005\u000e\u0000\u0000z|\u0003\u0014\n\u0000{z\u0001\u0000\u0000"+
		"\u0000{|\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}~\u0005\u000f"+
		"\u0000\u0000~\u0013\u0001\u0000\u0000\u0000\u007f\u0084\u0003\u0016\u000b"+
		"\u0000\u0080\u0081\u0005\u001e\u0000\u0000\u0081\u0083\u0003\u0016\u000b"+
		"\u0000\u0082\u0080\u0001\u0000\u0000\u0000\u0083\u0086\u0001\u0000\u0000"+
		"\u0000\u0084\u0082\u0001\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000"+
		"\u0000\u0085\u0015\u0001\u0000\u0000\u0000\u0086\u0084\u0001\u0000\u0000"+
		"\u0000\u0087\u008d\u0003\u0018\f\u0000\u0088\u0089\u0003\u001a\r\u0000"+
		"\u0089\u008a\u0003\u0018\f\u0000\u008a\u008c\u0001\u0000\u0000\u0000\u008b"+
		"\u0088\u0001\u0000\u0000\u0000\u008c\u008f\u0001\u0000\u0000\u0000\u008d"+
		"\u008b\u0001\u0000\u0000\u0000\u008d\u008e\u0001\u0000\u0000\u0000\u008e"+
		"\u0017\u0001\u0000\u0000\u0000\u008f\u008d\u0001\u0000\u0000\u0000\u0090"+
		"\u009a\u0005 \u0000\u0000\u0091\u009a\u0005!\u0000\u0000\u0092\u009a\u0005"+
		"\"\u0000\u0000\u0093\u009a\u0003\u001c\u000e\u0000\u0094\u0095\u0005\u000e"+
		"\u0000\u0000\u0095\u0096\u0003\u0016\u000b\u0000\u0096\u0097\u0005\u000f"+
		"\u0000\u0000\u0097\u009a\u0001\u0000\u0000\u0000\u0098\u009a\u0003\u0012"+
		"\t\u0000\u0099\u0090\u0001\u0000\u0000\u0000\u0099\u0091\u0001\u0000\u0000"+
		"\u0000\u0099\u0092\u0001\u0000\u0000\u0000\u0099\u0093\u0001\u0000\u0000"+
		"\u0000\u0099\u0094\u0001\u0000\u0000\u0000\u0099\u0098\u0001\u0000\u0000"+
		"\u0000\u009a\u0019\u0001\u0000\u0000\u0000\u009b\u009c\u0007\u0000\u0000"+
		"\u0000\u009c\u001b\u0001\u0000\u0000\u0000\u009d\u009e\u0005\u001f\u0000"+
		"\u0000\u009e\u001d\u0001\u0000\u0000\u0000\r%3CJOSXgt{\u0084\u008d\u0099";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}