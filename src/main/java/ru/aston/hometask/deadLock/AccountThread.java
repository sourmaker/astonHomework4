package ru.aston.hometask.deadLock;

public class AccountThread {


    public static void threads() {
        Account account = new Account(10000, 10000);
        new Thread(() -> account.transferFromAtoB(300)).start();

        new Thread(() -> account.transferFromBtoA(500)).start();
    }

}
