package com.example.muthu.quiz_app.Excercices;

class  A1 extends Thread{
    public void run() {
        for(int i = 0; i < 100; i++){
            System.out.println("Hi!");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class B1 extends Thread{
    public void run() {
        for(int i = 0; i < 100; i++){
            System.out.println("Hello");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

public class ThreadsExample {
    public static void main(String[] args) {
        A1 obj = new A1();
        B1 obj2 = new B1();

        try{
            obj.start();
            Thread.sleep(10);
            obj2.start();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
