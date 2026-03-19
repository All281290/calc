package ru.sbrf.test.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(value = "config")
public class ConfigContainer {
    private String appName;
    private String textForLog;
    private int textRepeat;
    private boolean serviceUp = true;

    private final long startTime = System.currentTimeMillis();

    public long getStartTime() {
        return startTime;
    }

    public boolean isServiceUp() {
        return serviceUp;
    }

    public void setServiceUp(boolean serviceUp) {
        this.serviceUp = serviceUp;
    }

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