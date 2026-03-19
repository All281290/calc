package ru.sbrf.test.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.sbrf.test.config.ConfigContainer;
import ru.sbrf.test.dto.HealthCheckResponse;

@RestController
public class HealthCheckRestController {
    private static final String HEALTH_CHECK_PATH = "/healthCheck";
    private final ConfigContainer configContainer;

    public HealthCheckRestController(ConfigContainer configContainer) {
        this.configContainer = configContainer;
    }

    @GetMapping(HEALTH_CHECK_PATH)
    public ResponseEntity<HealthCheckResponse> getHealth() {
        HealthCheckResponse response = new HealthCheckResponse();
        response.setAppName(configContainer.getAppName());

        response.setUptime(System.currentTimeMillis() - configContainer.getStartTime());

        if (configContainer.isServiceUp()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
        }
    }

    @GetMapping("/down")
    public String serviceDown() {
        configContainer.setServiceUp(false);
        return "Service is DOWN";
    }

    @GetMapping("/up")
    public String serviceUp() {
        configContainer.setServiceUp(true);
        return "Service is UP";
    }
}