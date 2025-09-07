package com.example.muthu.quiz_app.Excercices;

class C{
    public void show(){
        System.out.println("Showing things");
    }
}

public class AnonymousClass {

    public static void main(String[] args) {

        C obj = new C(){
            public void show(){
                System.out.println("Inside Anonymous Class");
            }
        };

        obj.show();

    }

}
