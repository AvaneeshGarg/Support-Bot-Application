package com.avaneesh.support_bot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.ai.openai.api-key=test-key",
		"spring.kafka.listener.auto-startup=false"
})
class SupportBotApplicationTests {

	@Test
	void contextLoads() {
	}

}
