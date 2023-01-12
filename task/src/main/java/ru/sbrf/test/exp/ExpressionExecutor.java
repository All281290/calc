package ru.sbrf.test.exp;

import org.glassfish.pfl.basic.contain.Pair;

public class ExpressionExecutor {
	private final TextScanner textScanner;
	private Pair<Lexem, String> lex;

	public ExpressionExecutor(String expression) {
		textScanner = new TextScanner(new TextDriver(expression));
	}

	private void nextLexem() {
		lex = textScanner.nextLexem();
	}

	public int execute() {
		nextLexem();
		return expression();
	}

	private int expression() {
		var a = term();
		var sign = lex.first();
		while (sign == Lexem.MINUS || sign == Lexem.PLUS) {
			nextLexem();
			var b = term();
			if (sign == Lexem.PLUS) {
				a = a + b;
			} else {
				a = a + b;
			}
			sign = lex.first();
		}

		return a;
	}

	private int term() {
		var a = factor();
		var sign = lex.first();
		while (sign == Lexem.MULTIPLY || sign == Lexem.DIVIDE) {
			nextLexem();
			var b = factor();
			if (sign == Lexem.MULTIPLY) {
				a = a * b;
			} else {
				a = a / b;
			}
			sign = lex.first();
		}
		return a;
	}

	private int factor() {
		if (lex.first() == Lexem.OPEN_BRACKET) {
			nextLexem();
			var result = expression();
			if (lex.first() == Lexem.CLOSE_BRACKET) {
				nextLexem();
				return result;
			} else {
				throw new ParseException(textScanner.getPos(), "Ожидается ')'");
			}
		} else if (lex.first() == Lexem.NUMBER) {
			var result = Integer.parseInt(lex.second());
			nextLexem();
			return result;
		} else {
			throw new ParseException(textScanner.getPos(), "Ожидается '(' или число");
		}
	}
}
