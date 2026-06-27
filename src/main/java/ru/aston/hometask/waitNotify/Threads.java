package ru.aston.hometask.waitNotify;

public class Threads {

    private static final Object MONITOR = new Object();
    private static final String ONE = "1";
    private static final String TWO = "2";
    private static String nextLetter = "1";

    public static void threadsPrintOneAndTwo() {
        new Thread(() -> {
            synchronized (MONITOR) {
                try {
                    while (true) {
                        try {
                            while (!nextLetter.equals("1")) {
                                MONITOR.wait();
                            }
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.print(ONE);
                        nextLetter = TWO;
                        Thread.sleep(500);
                        MONITOR.notify();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();

        new Thread(() -> {
            synchronized (MONITOR) {
                try {
                    while (true) {
                        try {
                            while (!nextLetter.equals("2")) {
                                MONITOR.wait();
                            }
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.print(TWO);
                        nextLetter = ONE;
                        Thread.sleep(500);
                        MONITOR.notify();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }
}
