package ru.sbrf.test;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import ru.sbrf.test.exp.ExpressionExecutor;
import ru.sbrf.test.rest.LogEntry;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestController
public class CalculatorRestController {
	private static final String CALCULATOR_PATH = "/calc";
	private static final String GET_LOGS = "/logs";
	private ConfigContainer configContainer;
	private final List<LogEntry> logs = new ArrayList<>();

	public CalculatorRestController(@Qualifier("configContainer") ConfigContainer configContainer) {
		this.configContainer = configContainer;
		var th = new Thread(this::clearLogs);
		th.start();
	}

	@PostMapping(CALCULATOR_PATH)
	public String getHealth(@RequestBody() String expression) {
		var i = Integer.toString(new ExpressionExecutor(expression).execute());
		var log = new LogEntry();
		log.setMessage(generateString());
		log.setExpression(expression + "=" + i);
		logs.add(log);
		return i;
	}

	@PostMapping(GET_LOGS)
	public List<String> getLogs() {
		var result = new ArrayList<String>();

		logs.forEach(logEntry -> result.add(logEntry.toString()));

		return result;
	}

	private String generateString() {
		return String.valueOf(configContainer.getTextForLog()).repeat(Math.max(0, configContainer.getTextRepeat()));
	}

	private void clearLogs() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		configContainer = null;
		logs.removeIf(logEntry -> logEntry.getLogTime() > System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(10));
	}
}
