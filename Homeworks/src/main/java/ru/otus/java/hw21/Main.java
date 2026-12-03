package ru.otus.java.hw21;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final Object monitor = new Object();
    private static char initLetter = 'A';
    private static int fullCycles = 0;
    private static boolean isFinished = false;

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.submit(() -> {
            while (!isFinished) {
                synchronized (monitor) {
                    try {
                        while (initLetter != 'A' && !isFinished) {
                            monitor.wait();
                        }
                        System.out.print("A");
                        initLetter = 'B';
                        monitor.notifyAll();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });
        executor.submit(() -> {
            while (!isFinished) {
                synchronized (monitor) {
                    try {
                        while (initLetter != 'B' && !isFinished) {
                            monitor.wait();
                        }
                        System.out.print("B");
                        initLetter = 'C';
                        monitor.notifyAll();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });
        executor.submit(() -> {
            while (!isFinished) {
                synchronized (monitor) {
                    try {
                        while (initLetter != 'C' && !isFinished) {
                            monitor.wait();
                        }
                        System.out.print("C");
                        fullCycles++;
                        if (fullCycles >= 5) {
                            isFinished = true;
                            monitor.notifyAll();
                            break;
                        }
                        initLetter = 'A';
                        monitor.notifyAll();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
