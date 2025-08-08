package com.ryan;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-10 20:08
 **/
public class Main {

    public static void main(String[] args) {
        PriorityBlockingQueue<Integer> integers = new PriorityBlockingQueue<>();
        integers.put(1);
    }

}
