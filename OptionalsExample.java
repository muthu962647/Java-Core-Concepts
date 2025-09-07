package com.example.muthu.quiz_app.Excercices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OptionalsExample {
    public static void main(String[] args) {

        List<String> arrayList = Arrays.asList("Muthu", "Kumar", "Bala");

        // convert to UpperCase and Method Reference
        List<String> arrayListUpper = arrayList.stream().map(String::toUpperCase).toList();

        String foundedName =  arrayListUpper.stream()
                .filter(name -> name.contains("MU"))
                .findFirst().orElse("Not found");

        System.out.println(foundedName);

    }
}
