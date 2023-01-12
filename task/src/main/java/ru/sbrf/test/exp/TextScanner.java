package ru.sbrf.test.exp;

import org.glassfish.pfl.basic.contain.Pair;

public class TextScanner {
	private final TextDriver textDriver;
	private int pos;

	public TextScanner(TextDriver textDriver) {this.textDriver = textDriver;}

	public Pair<Lexem, String> nextLexem() {
		while (textDriver.getCh() < ' ') {
			textDriver.nextChar();
		}

		pos = textDriver.getPos();
		for (Lexem lexem : Lexem.values()) {
			if (lexem.isFit(textDriver)) {
				return new Pair<>(lexem, lexem.parse(textDriver));
			}
		}

		throw new ParseException(textDriver.getPos(), "Недопустимый символ '" + textDriver.getCh() + "'");
	}

	public int getPos() {
		return pos;
	}
}
