package com.example.muthu.quiz_app.Excercices;

interface Computer{
    void code();
}

class Desktop implements Computer{
    public void code(){
        System.out.println("Code from Desktop...");
    }
}

class Laptop implements Computer{
    public void code(){
        System.out.println("Code from Laptop...");
    }
}

class Developer{
    public void devNeeds(Computer machine){
        machine.code();
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Developer dev = new Developer();
        dev.devNeeds(new Desktop());
    }
}
