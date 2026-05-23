package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Driver {
    static Logger logger = Logger.getLogger(Driver.class.getName());

    public static void main(String[] args) {
        try {
            runConcurrencyDemo();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "exception occured ", e);
        }
    }

    private static void runConcurrencyDemo() throws InterruptedException {
        LRUCache cache = new LRUCache(2);

        CountDownLatch startGate = new CountDownLatch(1);
        CountDownLatch doneGate = new CountDownLatch(4);
        List<Thread> threads = new ArrayList<>();

        threads.add(new Thread(() -> runTask(startGate, doneGate, 0, () -> {
            System.out.println(Thread.currentThread().getName() + " put(1, 1) -> " + cache.put(1, 1));
            System.out.println(Thread.currentThread().getName() + " get(1) -> " + cache.get(1));
        }), "worker-1"));

        threads.add(new Thread(() -> runTask(startGate, doneGate, 75, () -> {
            System.out.println(Thread.currentThread().getName() + " put(2, 2) -> " + cache.put(2, 2));
            System.out.println(Thread.currentThread().getName() + " get(2) -> " + cache.get(2));
        }), "worker-2"));

        threads.add(new Thread(() -> runTask(startGate, doneGate, 150, () -> {
            System.out.println(Thread.currentThread().getName() + " put(3, 3) -> " + cache.put(3, 3));
            System.out.println(Thread.currentThread().getName() + " get(1) -> " + cache.get(1));
        }), "worker-3"));

        threads.add(new Thread(() -> runTask(startGate, doneGate, 225, () -> {
            System.out.println(Thread.currentThread().getName() + " put(4, 4) -> " + cache.put(4, 4));
            System.out.println(Thread.currentThread().getName() + " get(3) -> " + cache.get(3));
            System.out.println(Thread.currentThread().getName() + " get(4) -> " + cache.get(4));
        }), "worker-4"));

        for (Thread thread : threads) {
            thread.start();
        }

        startGate.countDown();
        doneGate.await();

        System.out.println("Final cache checks:");
        printLookup(cache, 1);
        printLookup(cache, 2);
        printLookup(cache, 3);
        printLookup(cache, 4);
    }

    private static void printLookup(LRUCache cache, Object key) {
        try {
            System.out.println("get(" + key + ") -> " + cache.get(key));
        } catch (Exception e) {
            logger.log(Level.SEVERE, "final lookup failed for key " + key, e);
        }
    }

    private static void runTask(CountDownLatch startGate, CountDownLatch doneGate, long waitMillis, Task task) {
        try {
            startGate.await();
            Thread.sleep(waitMillis);
            task.run();
        } catch (Exception e) {
            logger.log(Level.SEVERE, Thread.currentThread().getName() + " failed", e);
            Thread.currentThread().interrupt();
        } finally {
            doneGate.countDown();
        }
    }

    @FunctionalInterface
    private interface Task {
        void run() throws Exception;
    }
}