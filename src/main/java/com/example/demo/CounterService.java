package com.example.demo;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class CounterService {

    private final Counter helloCounter;
    private final AppMetrics appMetrics;

    public CounterService(MeterRegistry registry, AppMetrics appMetrics) {
        this.helloCounter = Counter
                .builder("hello_requests_total")
                .description("Number of /hello requests")
                .register(registry);
        this.appMetrics = appMetrics;
    }

    public void increment() {
        // Micrometer metriği
        helloCounter.increment();

        // JMX MBean metriği
        appMetrics.incrementRequestCount();
    }
}