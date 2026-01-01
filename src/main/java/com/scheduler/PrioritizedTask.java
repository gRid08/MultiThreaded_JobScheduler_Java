package com.scheduler;

public class PrioritizedTask implements Runnable, Comparable<PrioritizedTask> {

    private final Runnable task;
    private final int priority;

    public PrioritizedTask(Runnable task, int priority) {
        this.task = task;
        this.priority = priority;
    }

    @Override
    public int compareTo(PrioritizedTask other) {
        return Integer.compare(other.priority, this.priority);
    }

    @Override
    public void run() {
        task.run();
    }
}


