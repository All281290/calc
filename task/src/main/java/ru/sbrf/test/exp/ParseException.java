package ru.sbrf.test.exp;

public class ParseException extends RuntimeException {
	public ParseException(int pos, String message) {
		super(String.format("[%d] %s", pos, message));
	}
}
