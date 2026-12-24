package com.avaneesh.support_bot.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.avaneesh.support_bot.entities.AnalyticsDaily;
import com.avaneesh.support_bot.entities.ChatMessage;
import com.avaneesh.support_bot.kafka.AnalyticsEventProcessor;
import com.avaneesh.support_bot.kafka.ChatEvent;
import com.avaneesh.support_bot.kafka.ChatEventProducer;
import com.avaneesh.support_bot.repositories.AnalyticsDailyRepository;
import com.avaneesh.support_bot.repositories.ChatRepository;
import com.avaneesh.support_bot.utils.LanguageDetectionUtil;

@ExtendWith(MockitoExtension.class)
class ChatOrchestratorServiceTest {

	@Mock
	private ChatRepository chatRepository;
	@Mock
	private FaqResponseService faqResponseService;
	@Mock
	private ChatWithLLMService chatWithLLMService;
	@Mock
	private LanguageDetectionUtil languageDetectionUtil;
	@Mock
	private ChatMetricsService chatMetricsService;
	@Mock
	private ChatEventProducer chatEventProducer;
	@Mock
	private AnalyticsDailyRepository analyticsDailyRepository;

	@InjectMocks
	private ChatOrchestratorService service;

	@BeforeEach
	void returnSavedMessage() {
		when(chatRepository.save(any())).thenAnswer(call -> call.getArgument(0));
	}

	@Test
	void faqAnswerSkipsLlmAndIsCountedAsFaqHit() {
		when(faqResponseService.getAnswer("hours?")).thenReturn(Optional.of("9 to 5"));

		ChatMessage message = service.handlequery("user-1", "hours?");

		assertThat(message.getResponse()).isEqualTo("9 to 5");
		assertThat(message.isAiGenerated()).isFalse();
		assertThat(message.getResponseTime()).isNotNull();
		verify(chatWithLLMService, never()).getApiResponse(anyString());

		AnalyticsDaily daily = processPublishedEvent();
		assertThat(daily.getFaqHits()).isEqualTo(1);
		assertThat(daily.getAiHits()).isZero();
	}

	@Test
	void unmatchedQueryFallsBackToLlmAndIsCountedAsAiHit() {
		when(faqResponseService.getAnswer("hello")).thenReturn(Optional.empty());
		when(chatWithLLMService.getApiResponse("hello")).thenReturn("Hi!");
		when(languageDetectionUtil.detect("hello")).thenReturn("en");

		ChatMessage message = service.handlequery("user-1", "hello");

		assertThat(message.getResponse()).isEqualTo("Hi!");
		assertThat(message.isAiGenerated()).isTrue();
		assertThat(message.getLanguage()).isEqualTo("en");
		assertThat(message.getResponseTime()).isNotNull();

		AnalyticsDaily daily = processPublishedEvent();
		assertThat(daily.getAiHits()).isEqualTo(1);
		assertThat(daily.getFaqHits()).isZero();
	}

	/** Feeds the event published by the service through the real analytics processor. */
	private AnalyticsDaily processPublishedEvent() {
		ArgumentCaptor<ChatEvent> event = ArgumentCaptor.forClass(ChatEvent.class);
		verify(chatEventProducer).publishChatEvent(event.capture());

		when(analyticsDailyRepository.findByDay(any())).thenReturn(Optional.empty());
		new AnalyticsEventProcessor(analyticsDailyRepository).updateFrom(event.getValue());

		ArgumentCaptor<AnalyticsDaily> daily = ArgumentCaptor.forClass(AnalyticsDaily.class);
		verify(analyticsDailyRepository).save(daily.capture());
		return daily.getValue();
	}
}
