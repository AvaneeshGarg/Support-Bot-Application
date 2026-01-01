package com.avaneesh.support_bot.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatEventConsumer {
	
	private final ObjectMapper mapper;
	private final AnalyticsEventProcessor analyticService;

	@KafkaListener(topics = "chat-events", groupId="${spring.kafka.consumer.group-id}")
	public void consume(ChatEvent event,
			@Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
			@Header(KafkaHeaders.OFFSET) long offset) {
		
		log.info("chat-events: partition={}, offset={}, payload={}", partition, offset, event);

		
		try {
            analyticService.updateFrom(event);
        } catch (Exception ex) {
            log.error("Failed to process chat event", ex);
        }
		
		
	}
}
