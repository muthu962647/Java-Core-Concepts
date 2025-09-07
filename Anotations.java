package com.example.muthu.quiz_app.Excercices;

interface Character{
    void angerLevel(int level);
    void intelligenceLevel(int level);
}

class Dad implements Character{
    @Override
    public void angerLevel(int level){
        System.out.println("The anger level of dad is " + level);
    }

    @Override
    public void intelligenceLevel(int level) {
        System.out.println("The anger level of dad is " + level);
    }
}

public class Anotations {
    public static void main(String[] args) {
        Dad dad = new Dad();
        dad.angerLevel(10);
    }
}
