package com.avaneesh.support_bot.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.avaneesh.support_bot.entities.ChatMessage;
import com.avaneesh.support_bot.kafka.ChatEvent;
import com.avaneesh.support_bot.kafka.ChatEventProducer;
import com.avaneesh.support_bot.repositories.ChatRepository;
import com.avaneesh.support_bot.repositories.FaqRepository;
import com.avaneesh.support_bot.utils.LanguageDetectionUtil;

@Service
public class ChatOrchestratorService {
	
	private final ChatRepository chatRepository;
	private final FaqResponseService faqResponseService;
	private final ChatWithLLMService chatWithLLMService;
	private final LanguageDetectionUtil languageDetectionUtil;
	private final ChatMetricsService chatMetricsService;
	private final ChatEventProducer chatEventProducer;


	public ChatOrchestratorService(ChatRepository chatRepository, FaqResponseService faqResponseService,
			ChatWithLLMService chatWithLLMService, LanguageDetectionUtil languageDetectionUtil,
			ChatMetricsService chatMetricsService, ChatEventProducer chatEventProducer) {
		super();
		this.chatRepository = chatRepository;
		this.faqResponseService = faqResponseService;
		this.chatWithLLMService = chatWithLLMService;
		this.languageDetectionUtil = languageDetectionUtil;
		this.chatMetricsService = chatMetricsService;
		this.chatEventProducer = chatEventProducer;
	}




	public ChatMessage handlequery(String userId, String query) {
		long start = System.currentTimeMillis( );
		
		ChatMessage message = new ChatMessage();
		message.setUserId(userId);
		message.setQuery(query);
		
		// if query already in FAQ
		Optional<String> faqAns = faqResponseService.getAnswer(query);
		
		if (faqAns.isPresent()) {
			message.setResponse(faqAns.get());
			message.setResponseSource("FAQ");
			message.setAiGenerated(false);
		}else {
			// ai response
			String aiResponse = chatWithLLMService.getApiResponse(query);
			message.setResponse(aiResponse);
			message.setResponseSource("AI");
			message.setAiGenerated(true);
			message.setLanguage(languageDetectionUtil.detect(query));
			
		}
		
		long end = System.currentTimeMillis();
		long latency = end - start;
		message.setResponseTime(latency);
		chatMetricsService.recordResponseTime(latency, message.getResponseSource());
		
		ChatMessage savedChat = chatRepository.save(message);
		
		publishChatEvent(savedChat, latency);
		
		return savedChat;
		
	}
		
		private void publishChatEvent(ChatMessage chat, long latency) {
	        ChatEvent event = new ChatEvent();
	        event.setId(chat.getId());
	        event.setUserId(chat.getUserId());
	        event.setQuery(chat.getQuery());
	        event.setResponseSource(chat.getResponseSource());
	        event.setResponseTimeMs(latency);
	        event.setLanguage(chat.getLanguage());
	        event.setTimestamp(chat.getTimestamp());

	        chatEventProducer.publishChatEvent(event);
	    }
}
