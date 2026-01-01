package com.avaneesh.support_bot.entities;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "chat_messages")
public class ChatMessage {
	
	@org.springframework.data.annotation.Id
	public String id;
	
	private String userId;
	private String response;
	private String query;
	
	private boolean aiGenerated;
	private String responseSource;
	
	private LocalDateTime timestamp  = LocalDateTime.now();
	private Long responseTime;
	
	private String language;

	public ChatMessage(String id, String userId, String response, String query, boolean aiGenerated,
			String responseSource, LocalDateTime timestamp, Long responseTime, String language) {
		super();
		this.id = id;
		this.userId = userId;
		this.response = response;
		this.query = query;
		this.aiGenerated = aiGenerated;
		this.responseSource = responseSource;
		this.timestamp = timestamp;
		this.responseTime = responseTime;
		this.language = language;
	}

	public ChatMessage() {}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public boolean isAiGenerated() {
		return aiGenerated;
	}

	public void setAiGenerated(boolean aiGenerated) {
		this.aiGenerated = aiGenerated;
	}

	public String getResponseSource() {
		return responseSource;
	}

	public void setResponseSource(String responseSource) {
		this.responseSource = responseSource;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public Long getResponseTime() {
		return responseTime;
	}

	public void setResponseTime(Long responseTime) {
		this.responseTime = responseTime;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	@Override
	public String toString() {
		return "ChatMessage [id=" + id + ", userId=" + userId + ", response=" + response + ", query=" + query
				+ ", aiGenerated=" + aiGenerated + ", responseSource=" + responseSource + ", timestamp=" + timestamp
				+ ", responseTime=" + responseTime + ", language=" + language + "]";
	}
	
	
	
}
