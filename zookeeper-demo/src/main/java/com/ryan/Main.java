package com.ryan;

import org.apache.zookeeper.Watcher;
import org.apache.zookeeper.ZooKeeper;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-04 21:37
 **/
public class Main {

    private static ZooKeeper zk;

    public static void main(String[] args) throws IOException, InterruptedException {
        init();
    }

    public static void init() throws IOException, InterruptedException {
        final String HOST = "localhost:2181";
        CountDownLatch latch = new CountDownLatch(1);
        zk = new ZooKeeper(HOST, 5000, watcher -> {
            if (watcher.getState() == Watcher.Event.KeeperState.SyncConnected) {
                latch.countDown();
            }
        });
        latch.await();
    }

    public static void destroy() throws InterruptedException {
        if (zk != null) {
            zk.close();
        }
    }

}
