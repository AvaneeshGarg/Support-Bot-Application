package com.avaneesh.support_bot.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.avaneesh.support_bot.entities.AnalyticsDaily;
import com.avaneesh.support_bot.services.AnalyticsQueryService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
	private final AnalyticsQueryService analyticsService;

	public AnalyticsController(AnalyticsQueryService analyticsService) {
		super();
		this.analyticsService = analyticsService;
	}
	
	@GetMapping("/daily")
	public ResponseEntity<AnalyticsDaily> getDailyAnalytics(
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        AnalyticsDaily analytics = (date == null) 
                ? analyticsService.getAnalyticsToday() 
                : analyticsService.getAnalyticsForDay(date);

        return (analytics == null) ? ResponseEntity.notFound().build()
                                   : ResponseEntity.ok(analytics);
    }
}
