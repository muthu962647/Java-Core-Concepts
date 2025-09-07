package com.example.muthu.quiz_app.Excercices;

class t1 implements Runnable{
    public void run(){
        System.out.println("Hello there!..");
    }
}

public class RunnableThread {
    public static void main(String[] args) {
        Runnable r1 = new t1();
        Thread t1 = new Thread(r1);
        t1.start();

        Runnable obj1 = () -> {
            for(int i = 0 ; i < 10; i++){
                System.out.println("Hi here " + i);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Runnable obj2 = () -> {
            for(int j = 0; j < 10 ; j++){
                System.out.println("Hello here " + j);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t2 = new Thread(obj1);
        Thread t3 = new Thread(obj2);

        t2.start();
        t3.start();


    }
}
