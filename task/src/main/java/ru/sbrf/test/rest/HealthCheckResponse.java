package ru.sbrf.test.rest;

public class HealthCheckResponse {
	private String appName;
	private long uptime;

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}
}
