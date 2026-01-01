package com.avaneesh.support_bot.kafka;

import com.avaneesh.support_bot.entities.AnalyticsDaily;
import com.avaneesh.support_bot.repositories.AnalyticsDailyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AnalyticsEventProcessor {

    private final AnalyticsDailyRepository repo;

	public void updateFrom(ChatEvent e) {
        LocalDate today = (e.getTimestamp() != null) ? e.getTimestamp().toLocalDate() : LocalDate.now();

        AnalyticsDaily doc = repo.findByDay(today).orElseGet(() -> {
            AnalyticsDaily d = new AnalyticsDaily();
            d.setDay(today);
            d.setId(today.toString());
            d.setTotalChats(0);
            d.setFaqHits(0);
            d.setAiHits(0);
            d.setAvgResponseTimeMs(0);
            return d;
        });

        long oldCount = doc.getTotalChats();
        long newCount = oldCount + 1;

        // Rolling average
        double newAvg = ((doc.getAvgResponseTimeMs() * oldCount) + e.getResponseTimeMs()) / (double) newCount;
        doc.setAvgResponseTimeMs(newAvg);

        doc.setTotalChats(newCount);
        if ("FAQ".equalsIgnoreCase(e.getResponseSource())) {
            doc.setFaqHits(doc.getFaqHits() + 1);
        } else {
            doc.setAiHits(doc.getAiHits() + 1);
        }

        repo.save(doc);
    }
}

