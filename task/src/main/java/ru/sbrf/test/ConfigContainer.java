package ru.sbrf.test;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component(value = "configContainer")
@Configuration()
@EnableConfigurationProperties()
@ConfigurationProperties(value = "config")
public class ConfigContainer {
	private String appName;
	private String textForLog;
	private int textRepeat;

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getTextForLog() {
		return textForLog;
	}

	public void setTextForLog(String textForLog) {
		this.textForLog = textForLog;
	}

	public int getTextRepeat() {
		return textRepeat;
	}

	public void setTextRepeat(int textRepeat) {
		this.textRepeat = textRepeat;
	}
}
