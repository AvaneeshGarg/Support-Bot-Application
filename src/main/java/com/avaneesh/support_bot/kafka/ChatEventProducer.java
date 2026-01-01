package com.avaneesh.support_bot.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

//Kafka producer service - every chat should be published to Kafka

@Service
public class ChatEventProducer {
	private final KafkaTemplate<String, ChatEvent> kafkaTemplate;
	public ChatEventProducer(KafkaTemplate<String, ChatEvent> kafkaTemplate, ObjectMapper objectMapper) {
		super();
		this.kafkaTemplate = kafkaTemplate;
	}

	public void publishChatEvent(ChatEvent event) {
        kafkaTemplate.send("chat-events", event).whenComplete((result, ex)-> {
        	if (ex == null) {
                var meta = result.getRecordMetadata();
                System.out.println("Sent event to topic=" + meta.topic() +
                        " partition=" + meta.partition() +
                        " offset=" + meta.offset());
            } else {
                System.err.println("Failed to send event: " + ex.getMessage());
            }
        });
    }
}
