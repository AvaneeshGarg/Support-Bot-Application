package com.avaneesh.support_bot.entities;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "analytics_daily")
public class AnalyticsDaily {

    @Id
    private String id;           
    private LocalDate day;

    private long totalChats;
    private long faqHits;
    private long aiHits;
    private double avgResponseTimeMs;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public LocalDate getDay() {
		return day;
	}
	public void setDay(LocalDate day) {
		this.day = day;
	}
	public long getTotalChats() {
		return totalChats;
	}
	public void setTotalChats(long totalChats) {
		this.totalChats = totalChats;
	}
	public long getFaqHits() {
		return faqHits;
	}
	public void setFaqHits(long faqHits) {
		this.faqHits = faqHits;
	}
	public long getAiHits() {
		return aiHits;
	}
	public void setAiHits(long aiHits) {
		this.aiHits = aiHits;
	}
	public double getAvgResponseTimeMs() {
		return avgResponseTimeMs;
	}
	public void setAvgResponseTimeMs(double avgResponseTimeMs) {
		this.avgResponseTimeMs = avgResponseTimeMs;
	}

    
}
