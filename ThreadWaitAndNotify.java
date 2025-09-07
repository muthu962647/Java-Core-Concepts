package com.example.muthu.quiz_app.Excercices;

class T1 extends Thread{
    @Override
    public void run(){
        System.out.println("Running : "+ Thread.currentThread().getName());

        try {
            synchronized (this){
                wait();// here synchronization is important because it belongs to an object not Thread Class otherwise it will throw outIllegalMonitorStateException error
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Wait ended");

    }
}

public class ThreadWaitAndNotify {
    public static void main(String[] args) throws InterruptedException {
        T1 t1 = new T1();
        t1.start();
        Thread.sleep(120);
        System.out.println("Before Releasing Thread");
        synchronized (t1){
            t1.notify();
        }
    }
}
