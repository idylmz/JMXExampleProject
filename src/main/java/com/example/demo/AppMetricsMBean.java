package com.example.demo;

public interface AppMetricsMBean {
    long getRequestCount();
    void incrementRequestCount();
}