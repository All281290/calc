package ru.sbrf.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.ImportResource;
import org.springframework.stereotype.Component;

@ServletComponentScan
@SpringBootApplication
@ImportResource({"classpath*:rest.xml"})
@Component
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}
