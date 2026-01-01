package com.scheduler;

public interface Job extends Runnable, Comparable<Job> {

    String getJobId();

    int getPriority();

    @Override
    default int compareTo(Job other) {
        return Integer.compare(other.getPriority(), this.getPriority());
    }
}

