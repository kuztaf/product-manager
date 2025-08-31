package com.example.webfluxapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
	"spring.data.mongodb.uri=mongodb://localhost:27017/webflux_products_test"
})
class WebfluxApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
