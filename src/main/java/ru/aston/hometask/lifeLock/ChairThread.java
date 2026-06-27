package ru.aston.hometask.lifeLock;

public class ChairThread {


    public static void threads() {
        OneChair oneChair = new OneChair();
        new Thread(() -> oneChair.politePersonA("alex")).start();

        new Thread(() -> oneChair.politePersonB("max")).start();
    }

}
