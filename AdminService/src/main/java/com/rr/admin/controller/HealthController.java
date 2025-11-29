package com.rr.admin.controller;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PreDestroy;
import jakarta.servlet.ServletContext;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/public")
@Slf4j
public class HealthController {

	private final Logger LOGGER = LoggerFactory.getLogger(HealthController.class);

	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	private ServletContext context;

	@GetMapping("/health")
	public Map<String, String> health() {

		Map<String, String> output = new HashMap<String, String>();
		output.put("response", "Admin-Service is Up & Running");

		return output;
	}

	@PreDestroy
	public void onExit() {
		Resource resource = resourceLoader.getResource("classpath:/banner.txt");
		System.out
				.println("############################### Stopping Administration Service ##########################");
		try (Reader reader = new InputStreamReader(resource.getInputStream())) {
			System.out.println(FileCopyUtils.copyToString(reader));
			Thread.sleep(5 * 1000L);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			LOGGER.info("{}", e.getMessage());
		}
		System.out.println("############################### Stopped Administration Service ##########################");
	}

}
