package com.avaneesh.support_bot.entities;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;

@Document(collection = "faqs")
public class FAQ {
	
	@Id
	private String id;
	
	@NotBlank
	private String question;
	
	@NotBlank
	private String answer;
	
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	private boolean active;
	
	private int viewCount;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public int getViewCount() {
		return viewCount;
	}

	public void setViewCount(int viewCount) {
		this.viewCount = viewCount;
	}

	@Override
	public String toString() {
		return "FAQ [id=" + id + ", question=" + question + ", answer=" + answer + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + ", active=" + active + ", viewCount=" + viewCount + "]";
	}
	
	
}
