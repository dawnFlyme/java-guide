package com.flyme.guide;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {
        // 创建三个异步任务
        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> {
            // 第一个任务的逻辑
            System.out.println("Task 1 started");
            // 模拟任务执行时间
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Task 1 completed");
            return "Result of Task 1";
        });

        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> {
            // 第二个任务的逻辑
            System.out.println("Task 2 started");
            // 模拟任务执行时间
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Task 2 completed");
            return "Result of Task 2";
        });

        CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> {
            // 第三个任务的逻辑
            System.out.println("Task 3 started");
            // 模拟任务执行时间
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Task 3 completed");
            return "Result of Task 3";
        });

        // 等待三个任务都完成
        final String stringCompletableFuture = CompletableFuture.allOf(task1, task2, task3)
                .thenApply((results) -> {
                    System.out.println("sadasd"+results);
                    // 三个任务都完成后的业务处理
                    System.out.println("All tasks completed. Performing business processing.");
                    // 获取每个任务的执行结果
                    String result1 = task1.join();
                    String result2 = task2.join();
                    String result3 = task3.join();
                    System.out.println("Task 1 result: " + result1);
                    System.out.println("Task 2 result: " + result2);
                    System.out.println("Task 3 result: " + result3);
                    return "All tasks completed.";
                }).join();// 等待业务处理完成


        System.out.println(stringCompletableFuture);
        System.out.println("All tasks and business processing completed");

    }
}
