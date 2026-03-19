package ru.sbrf.test.exp;

public class LexemData {
    private final Lexem lexem;
    private final String value;

    public LexemData(Lexem lexem, String value) {
        this.lexem = lexem;
        this.value = value;
    }

    public Lexem getLexem() {
        return lexem;
    }

    public String getValue() {
        return value;
    }
}