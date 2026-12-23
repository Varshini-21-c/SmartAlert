package com.example.SmartAlert;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SmartAlertApplicationTests {

	@Test
	void migratedSchemaIsAvailable(@org.springframework.beans.factory.annotation.Autowired HealthController controller) {
		org.junit.jupiter.api.Assertions.assertEquals("UP", controller.health().get("database"));
	}

}
