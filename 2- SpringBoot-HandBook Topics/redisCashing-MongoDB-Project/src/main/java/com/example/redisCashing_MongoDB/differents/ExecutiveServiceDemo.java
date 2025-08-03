package com.example.redisCashing_MongoDB.differents;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ExecutiveServiceDemo {


    public static void main(String[] args) {

//
//        ExecutorService fiexdExecutor = Executors.newFixedThreadPool(3);
//
//        for (int i = 0; i < 7; i++) {
//            int taskId = i;
//            fiexdExecutor.execute(() -> {   // haynfez el task de 3al 3 thread  y3ny kol thread hy4t8al 2 time
//                        System.out.println("[Fixed] Task " + taskId + " running on " + Thread.currentThread().getName());
//                        try {
//                            Thread.sleep(1000);
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
//            );
//
//
//        }
//
//
//        fiexdExecutor.shutdown();


//
//        ExecutorService cachedExecutor = Executors.newCachedThreadPool();
//
//        for (int i = 0; i < 7; i++) {
//            int taskId = i;
//            cachedExecutor.execute(() -> {   //
//                        System.out.println("[Cached] Task " + taskId + " running on " + Thread.currentThread().getName());
//                        try {
//                            Thread.sleep(1000);
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                    }
//            );
//
//
//        }
//
//
//        cachedExecutor.shutdown();
//    }


//    ExecutorService singleExecutor = Executors.newSingleThreadExecutor();
//
//        for (int i = 0; i < 7; i++) {
//        int taskId = i;
//            singleExecutor.execute(() -> {   //
//                    System.out.println("[Single] Task " + taskId + " running on " + Thread.currentThread().getName());
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//        );
//
//
//    }
//        singleExecutor.shutdown();



        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task = () -> {
            System.out.println("[Scheduled] Task running at " + System.currentTimeMillis() + " on " + Thread.currentThread().getName());
        };

        // Schedule task to run once after 2 seconds
        scheduler.schedule(task, 2, TimeUnit.SECONDS);

        // Schedule task to run repeatedly every 3 seconds after an initial delay of 1 second
        scheduler.scheduleAtFixedRate(task, 1, 3, TimeUnit.SECONDS);

        // Shutdown the scheduler after 10 seconds
        scheduler.schedule(() -> {
            System.out.println("Shutting down scheduler...");
            scheduler.shutdown();
        }, 10, TimeUnit.SECONDS);
    }
}

