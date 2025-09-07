package com.example.muthu.quiz_app.Excercices;


import java.util.Arrays;
import java.util.List;

class Person{
    public String name;
    Person(String name){
        this.name = name;
    }
}

// Person::new is the constructor Reference Here
public class ConstructorReference {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Muthu", "Kumar", "Bala");


        List<Person> persons = names.stream().map(Person::new).toList();

        for(Person p : persons){
            System.out.println(p.name);
        }
    }

}
