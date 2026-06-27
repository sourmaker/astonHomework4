package ru.aston.hometask.lifeLock;


public class OneChair {
    private boolean isBlocked = true;
    private String name;


    public synchronized void politePersonA(String name) {
        while (isBlocked) {
            System.out.println(name + " wants to sit on the chair");
            try {
                wait(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (name.equals(this.name)) {
                isBlocked = false;
                break;
            }
        }
    }

    public synchronized void politePersonB(String name) {
        while (isBlocked) {
            System.out.println(name + " wants to sit on the chair");
            try {
                wait(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (name.equals(this.name)) {
                isBlocked = false;
                break;
            }
        }
    }
}
