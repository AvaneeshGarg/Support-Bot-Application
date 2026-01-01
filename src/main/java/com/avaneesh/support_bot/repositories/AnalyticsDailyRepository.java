package com.avaneesh.support_bot.repositories;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.avaneesh.support_bot.entities.AnalyticsDaily;

public interface AnalyticsDailyRepository extends MongoRepository<AnalyticsDaily,String>{
	Optional<AnalyticsDaily> findByDay(LocalDate day);
}
