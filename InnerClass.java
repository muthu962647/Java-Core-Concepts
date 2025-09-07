package com.example.muthu.quiz_app.Excercices;

class A{
    class B{
        public void printHello(){
            System.out.println("Hello World");
        }
    }
}

class Animal{
    static class Bird{
        public void printHello(){
            System.out.println("Hello World in Static Class");
        }
    }
}

public class InnerClass {

    public static void main(String[] args) {

        A obj = new A();
        A.B bClass = obj.new B();
        bClass.printHello();

        Animal.Bird birdObj = new Animal.Bird();

        birdObj.printHello();

    }
}
