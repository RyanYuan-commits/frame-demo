package com.ryan;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-10 20:08
 **/
public class Main {

    static ThreadPoolExecutor executor = new ThreadPoolExecutor(
            5, 10, 1000,
            TimeUnit.MICROSECONDS, new ArrayBlockingQueue<>(20),
            new ThreadPoolExecutor.CallerRunsPolicy()
    );

    public static void main(String[] args) {
        CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(() -> 1 + 3, executor);
        completableFuture.thenAccept(System.out::println);
    }

}
