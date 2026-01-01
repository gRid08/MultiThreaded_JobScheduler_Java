package com.scheduler;

import java.util.concurrent.atomic.AtomicLong;

public class SchedulerMetrics {

    private final AtomicLong submittedJobs = new AtomicLong();
    private final AtomicLong completedJobs = new AtomicLong();
    private final AtomicLong failedJobs = new AtomicLong();

    public void jobSubmitted() {
        submittedJobs.incrementAndGet();
    }

    public void jobCompleted() {
        completedJobs.incrementAndGet();
    }

    public void jobFailed() {
        failedJobs.incrementAndGet();
    }

    @Override
    public String toString() {
        return "Metrics{" +
                "submitted=" + submittedJobs.get() +
                ", completed=" + completedJobs.get() +
                ", failed=" + failedJobs.get() +
                '}';
    }
}

