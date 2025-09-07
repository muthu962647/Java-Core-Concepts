package com.example.muthu.quiz_app.Excercices;

@java.lang.FunctionalInterface
interface Ronaldo{
    void whatHeDoes();
}

public class FunctionalInterface {
    public static void main(String[] args) {
        Ronaldo ronaldo = new Ronaldo() {
            @Override
            public void whatHeDoes(){
                System.out.println("He only kicks");
            }
        };

        ronaldo.whatHeDoes();
    }
}
