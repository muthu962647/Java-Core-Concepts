package com.example.muthu.quiz_app.Excercices;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Parents implements Cloneable{
    private String name;
    private int age;


    @Override
    public Parents clone() throws CloneNotSupportedException{
        return (Parents)super.clone();
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Parents p1 = Parents.builder().
                name("muthu").
                age(24).
                build();
        Parents p2 = p1.clone();

        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p1 == p2);

    }
}

class Address{

    private String city;

    Address(String city){
        this.city = city;
    }
}


