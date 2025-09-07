package com.example.muthu.quiz_app.Excercices;

class Send extends Thread{

    private int number;

    Send(int number){
        this.number = number;
    }

    @Override
    public void run(){
        System.out.println("Running : " + number);
    }
}

public class ThreadJoin {

    public static void main(String[] args) throws InterruptedException {
        Send s1 = new Send(1);
        Send s2 = new Send(2);

        s1.start();
        s2.start();

        s1.join();
        s2.join();
        System.out.println("Ended");
    }
}
