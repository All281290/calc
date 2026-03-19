package ru.sbrf.test.exp;

public class ExpressionExecutor {
	private final TextScanner textScanner;
	private LexemData lex;

	public ExpressionExecutor(String expression) {
		textScanner = new TextScanner(new TextDriver(expression));
	}

	private void nextLexem() {
		lex = textScanner.nextLexem();
	}

	public int execute() {
		nextLexem();
		int result = expression();

		if (lex.getLexem() != Lexem.EOT) {
			throw new ParseException(textScanner.getPos(), "Лишние символы в конце");
		}

		return result;
	}

	private int expression() {
		var a = term();
		var sign = lex.getLexem();

		while (sign == Lexem.MINUS || sign == Lexem.PLUS) {
			nextLexem();
			var b = term();

			if (sign == Lexem.PLUS) {
				a = a + b;
			} else {
				a = a - b;
			}

			sign = lex.getLexem();
		}

		return a;
	}

	private int term() {
		var a = factor();
		var sign = lex.getLexem();

		while (sign == Lexem.MULTIPLY || sign == Lexem.DIVIDE) {
			nextLexem();
			var b = factor();

			if (sign == Lexem.MULTIPLY) {
				a = a * b;
			} else {
				if (b == 0) {
					throw new ArithmeticException("Деление на ноль");
				}
				a = a / b;
			}

			sign = lex.getLexem();
		}

		return a;
	}

	private int factor() {
		if (lex.getLexem() == Lexem.OPEN_BRACKET) {
			nextLexem();
			var result = expression();

			if (lex.getLexem() == Lexem.CLOSE_BRACKET) {
				nextLexem();
				return result;
			} else {
				throw new ParseException(textScanner.getPos(), "Ожидается ')'");
			}

		} else if (lex.getLexem() == Lexem.NUMBER) {
			var result = Integer.parseInt(lex.getValue());
			nextLexem();
			return result;
		} else {
			throw new ParseException(textScanner.getPos(), "Ожидается '(' или число");
		}
	}
}