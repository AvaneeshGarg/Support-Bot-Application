package com.avaneesh.support_bot.services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.avaneesh.support_bot.entities.AnalyticsDaily;
import com.avaneesh.support_bot.repositories.AnalyticsDailyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalyticsQueryService {
	
	private final AnalyticsDailyRepository analyticsDailyRepository;


	public AnalyticsDaily getAnalyticsForDay(LocalDate date) {
		return analyticsDailyRepository.findByDay(date).orElse(null);
	}
	
	public AnalyticsDaily getAnalyticsToday() {
		return getAnalyticsForDay(LocalDate.now());
	}
}
