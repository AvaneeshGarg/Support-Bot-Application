package com.avaneesh.support_bot.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatWithLLMService {
	
	private final ChatClient chatClient;

	public ChatWithLLMService(ChatClient.Builder builder) {
		super();
		this.chatClient = builder.build();
	}
	
	public String getApiResponse(String query) {
		return chatClient
				.prompt()
				.user(query)
				.call()
				.content();
	}
}
