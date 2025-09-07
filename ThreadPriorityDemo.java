package com.example.muthu.quiz_app.Excercices;

class PriorityWorker extends Thread {
    public PriorityWorker(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " running iteration " + i);
        }
    }
}

public class ThreadPriorityDemo {
    public static void main(String[] args) {
        PriorityWorker low = new PriorityWorker("Low Priority Thread");
        PriorityWorker normal = new PriorityWorker("Normal Priority Thread");
        PriorityWorker high = new PriorityWorker("High Priority Thread");

        // set priorities
        low.setPriority(Thread.MIN_PRIORITY);     // 1
        normal.setPriority(Thread.NORM_PRIORITY); // 5 (default)
        high.setPriority(Thread.MAX_PRIORITY);    // 10

        // start threads
        low.start();
        normal.start();
        high.start();
    }
}
