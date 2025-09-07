package com.example.muthu.quiz_app.Excercices;

abstract class LivingThing {
    public abstract void move();
}

interface BirdsHabits {
    void eat();
}

class Bird extends LivingThing implements BirdsHabits {
    @Override
    public void move() {
        System.out.println("This one gets to fly since it's a bird");
    }

    @Override
    public void eat() {
        System.out.println("The eating sound is Gwakk!!");
    }
}

public class InterfaceAndAbstraction {
    public static void main(String[] args) {
        Bird bird = new Bird();
        bird.move();
        bird.eat();
    }

    public void printHelloWorld(){
        System.out.println("Hello World");
    }
}
