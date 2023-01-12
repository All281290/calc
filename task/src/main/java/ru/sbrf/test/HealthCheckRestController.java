package ru.sbrf.test;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.sbrf.test.rest.HealthCheckResponse;

@RestController
public class HealthCheckRestController {
	private static final String HEALTH_CHECK_PATH = "/healthCheck";
	private final ConfigContainer configContainer;

	public HealthCheckRestController(@Qualifier("configContainer") ConfigContainer configContainer) {
		this.configContainer = configContainer;
	}

	@GetMapping(HEALTH_CHECK_PATH)
	public HealthCheckResponse getHealth() {
		var hcr = new HealthCheckResponse();
		hcr.setAppName(configContainer.getAppName());
		hcr.setUptime(System.currentTimeMillis());
		return hcr;
	}
}
