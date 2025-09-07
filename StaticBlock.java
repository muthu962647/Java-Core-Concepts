package com.example.muthu.quiz_app.Excercices;

public class StaticBlock {
    static {
        System.out.println("Static block executed!");
    }

    public StaticBlock() {
        System.out.println("Constructor executed!");
    }

    public static void main(String[] args) {
        System.out.println("Main method started!");
        StaticBlock d1 = new StaticBlock();
        StaticBlock d2 = new StaticBlock();
    }
}
