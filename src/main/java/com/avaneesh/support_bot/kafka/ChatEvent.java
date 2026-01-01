package com.avaneesh.support_bot.kafka;

import java.time.LocalDateTime;

import groovy.transform.ToString;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// lightweight event DTO
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ChatEvent {
    private String id;
    private String userId;
    private String query;
    private String responseSource;   
    private long responseTimeMs;
    private String language;
    private LocalDateTime timestamp;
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
	public String getQuery() {
		return query;
	}
	public void setQuery(String query) {
		this.query = query;
	}
	public String getResponseSource() {
		return responseSource;
	}
	public void setResponseSource(String responseSource) {
		this.responseSource = responseSource;
	}
	public long getResponseTimeMs() {
		return responseTimeMs;
	}
	public void setResponseTimeMs(long responseTimeMs) {
		this.responseTimeMs = responseTimeMs;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

    
}

