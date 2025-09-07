package com.example.muthu.quiz_app.Excercices;

abstract class Vehicle{
    abstract void speed();
}

public class AnonymousInnerClass {

    public static void main(String[] args) {

        Vehicle car = new Vehicle(){
            @Override
            void speed(){
                System.out.println("It's speed");
            }
        };

        car.speed();

    }
}
