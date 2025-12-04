package com.example.demo;

public class AppMetrics implements AppMetricsMBean {

    private long requestCount = 0;

    @Override
    public synchronized long getRequestCount() {
        return requestCount;
    }

    @Override
    public synchronized void incrementRequestCount() {
        requestCount++;
    }
}