package ru.sbrf.test.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.sbrf.test.config.ConfigContainer;
import ru.sbrf.test.dto.LogEntry;
import ru.sbrf.test.exp.ExpressionExecutor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@RestController
public class CalculatorRestController {
    private static final String CALCULATOR_PATH = "/calc";
    private static final String GET_LOGS = "/logs";
    private final ConfigContainer configContainer;

    private final List<LogEntry> logs = Collections.synchronizedList(new ArrayList<>());

    public CalculatorRestController(ConfigContainer configContainer) {
        this.configContainer = configContainer;
    }


    @PostMapping(CALCULATOR_PATH)
    public ResponseEntity<String> calculate(@RequestBody String expression) {
        try {
            if (expression == null || expression.trim().isEmpty()) {
                throw new IllegalArgumentException("Пустое выражение");
            }

            int result = new ExpressionExecutor(expression).execute();

            LogEntry log = new LogEntry();
            log.setExpression(expression + "=" + result);
            log.setMessage(generateString());
            logs.add(log);

            return ResponseEntity.ok(String.valueOf(result));

        } catch (Exception e) {
            LogEntry log = new LogEntry();
            log.setExpression(expression);
            log.setMessage("ERROR: " + e.getMessage());
            logs.add(log);

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping(GET_LOGS)
    public List<LogEntry> getLogs() {
        synchronized (logs) {
            return new ArrayList<>(logs);
        }
    }

    private String generateString() {
        int repeat = Math.min(configContainer.getTextRepeat(), 1000);
        String text = configContainer.getTextForLog();
        if (text == null) {
            text = "";
        }
        return text.repeat(repeat);
    }
}