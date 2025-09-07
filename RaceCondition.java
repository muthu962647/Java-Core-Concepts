package com.example.muthu.quiz_app.Excercices;

class Counter{
    private int counter;

    public synchronized void incrementCounter(){
        counter++;
    }

    public int getCounter(){
        return counter;
    }

}

public class RaceCondition {
    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();


        Runnable r1 = () -> {
            for(int i = 0; i < 10000; i++){
                counter.incrementCounter();
            }
        };
        Runnable r2 = () -> {
            for(int i = 0; i < 10000; i++){
                counter.incrementCounter();
            }
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(counter.getCounter());

    }
}
