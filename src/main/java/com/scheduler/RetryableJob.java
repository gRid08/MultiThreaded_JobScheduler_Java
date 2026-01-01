package com.scheduler;

public abstract class RetryableJob implements Job {

    private final String jobId;
    private final int priority;
    private int retriesLeft;

    protected RetryableJob(String jobId, int priority, int retriesLeft) {
        this.jobId = jobId;
        this.priority = priority;
        this.retriesLeft = retriesLeft;
    }

    @Override
    public String getJobId() {
        return jobId;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    public boolean canRetry() {
        return retriesLeft-- > 0;
    }
}
