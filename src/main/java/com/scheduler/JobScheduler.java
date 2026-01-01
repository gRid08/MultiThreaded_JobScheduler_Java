package com.scheduler;

import java.util.concurrent.*;

public class JobScheduler {

    private final ThreadPoolExecutor executor;
    private final SchedulerMetrics metrics = new SchedulerMetrics();

    public JobScheduler(int workers, int queueCapacity) {

        BlockingQueue<Runnable> queue =
                new PriorityBlockingQueue<>();

        this.executor = new ThreadPoolExecutor(
                workers,
                workers,
                0L,
                TimeUnit.MILLISECONDS,
                queue,
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }

    public void submit(Job job) {
        metrics.jobSubmitted();
        executor.execute(wrap(job));
    }

    private PrioritizedTask wrap(Job job) {
        return new PrioritizedTask(() -> {
            try {
                job.run();
                metrics.jobCompleted();
            } catch (Exception e) {
                handleFailure(job, e);
            }
        }, job.getPriority());
    }

    private void handleFailure(Job job, Exception e) {
        if (job instanceof RetryableJob retryable && retryable.canRetry()) {
            submit(job);
        } else {
            metrics.jobFailed();
            System.err.println(
                    "Job failed permanently: " + job.getJobId()
            );
        }
    }

    public void shutdownGracefully() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println(metrics);
    }
}
