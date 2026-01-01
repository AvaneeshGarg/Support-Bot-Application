package com.avaneesh.support_bot.services;

import org.springframework.stereotype.Service;

import io.micrometer.core.instrument.MeterRegistry;

@Service
public class ChatMetricsService {

    private final MeterRegistry meterRegistry;

    public ChatMetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public void recordResponseTime(long durationMs, String source) {
        meterRegistry.timer("chat.response.time", "source", source)
                     .record(durationMs, java.util.concurrent.TimeUnit.MILLISECONDS);
    }
}
