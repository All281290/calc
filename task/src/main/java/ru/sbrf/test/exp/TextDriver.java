package ru.sbrf.test.exp;

public class TextDriver {
	public static final int END_OF_TEXT = '\uffff';

	private final String text;
	private int pos;
	private char ch;

	public TextDriver(String text) {
		this.text = text;
		pos = 0;
		nextChar();
	}

	public char nextChar() {
		if (pos < text.length() - 1) {
			ch = text.charAt(++pos);
		} else {
			ch = END_OF_TEXT;
		}

		return ch;
	}

	public char getCh() {
		return ch;
	}

	public int getPos() {
		return pos;
	}
}
