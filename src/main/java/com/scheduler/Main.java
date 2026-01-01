package com.scheduler;

public class Main {

    public static void main(String[] args) {

        JobScheduler scheduler = new JobScheduler(4, 20);

        for (int i = 1; i <= 15; i++) {
            int jobNumber = i;

            scheduler.submit(new RetryableJob(
                    "JOB-" + jobNumber,
                    jobNumber % 3,
                    2
            ) {
                @Override
                public void run() {
                    System.out.println(
                            "Executing " + getJobId() +
                                    " on " + Thread.currentThread().getName()
                    );

                    if (jobNumber % 5 == 0) {
                        throw new RuntimeException("Simulated failure");
                    }
                }
            });
        }

        scheduler.shutdownGracefully();
    }
}

