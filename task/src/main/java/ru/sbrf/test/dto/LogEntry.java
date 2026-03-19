package ru.sbrf.test.dto;

public class LogEntry {

	private long logTime;
	private String expression;
	private String message;

	public LogEntry() {
		this.logTime = System.currentTimeMillis();
	}

	public long getLogTime() {
		return logTime;
	}

	public String getExpression() {
		return expression;
	}

	public void setExpression(String expression) {
		this.expression = expression;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "LogEntry{" +
				"logTime=" + logTime +
				", expression='" + expression + '\'' +
				", message='" + message + '\'' +
				'}';
	}
}