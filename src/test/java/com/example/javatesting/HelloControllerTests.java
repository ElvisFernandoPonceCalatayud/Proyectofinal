package com.example.javatesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloControllerTests {

	private final HelloController controller = new HelloController();

	@Test
	void returnsGreeting() {
		assertEquals("Hello, Spring Boot!", controller.hello().message());
	}

}
