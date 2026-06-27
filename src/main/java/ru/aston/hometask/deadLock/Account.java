package ru.aston.hometask.deadLock;

public class Account {
    private int amountA;
    private int amountB;

    private final Object monitorA = new Object();
    private final Object monitorB = new Object();

    public Account(int amountA, int amountB) {
        this.amountA = amountA;
        this.amountB = amountB;
    }

    public void transferFromAtoB(int amount) {
        synchronized (monitorA) {
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (amount <= amountA) {
                System.out.println("There are sufficient funds in account A. Please await");
                synchronized (monitorB) {
                    try {
                        Thread.sleep(1500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    amountA -= amount;
                    amountB += amount;
                }
            } else {
                System.out.println("Not enough money");
            }
        }
    }

    public void transferFromBtoA(int amount) {
        synchronized (monitorB) {
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (amount <= amountB) {
                System.out.println("There are sufficient funds in account В. Please await");
                synchronized (monitorA) {
                    try {
                        Thread.sleep(1500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    amountB -= amount;
                    amountA += amount;
                }
            } else {
                System.out.println("Not enough money");
            }
        }
    }
}
