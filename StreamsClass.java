package com.example.muthu.quiz_app.Excercices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class StreamsClass {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 3, 5);

        // Using lambda directly inside forEach to print each number
        nums.stream().forEach((n) -> System.out.println(n));

        // Creating a Consumer using an anonymous class
        // Consumer is a functional interface that takes an input and returns nothing (used for side effects like printing)
        Consumer<Integer> con = new Consumer<Integer>() {
            @Override
            public void accept(Integer n) {
                System.out.println(n);
            }
        };

        // Creating a Consumer using a lambda expression (more concise)
        Consumer<Integer> con1 = (n) -> System.out.println(n);

        // Using the Consumer in forEach to print each number
        // forEach accepts a Consumer and applies it to every element in the list
        nums.forEach(con1);

        System.out.println("Hello");


        //Stream Concept

        int res = nums.stream()
                .map((n) -> n*2)
                .filter(n -> n % 10 != 0)
                .sorted()
                .reduce(0,(a,b) -> a+b);

//        System.out.println(STR."res \{res}");

        //Filter Concept
        Predicate<Integer> p = new Predicate<Integer>() {

            @Override
            public boolean test(Integer n){
                return n%2 ==0;
            }
        };
        //Eg
        nums.stream().filter(p);

        // Map's concept
        Function<Integer, Integer> fun = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer integer) {
                return integer*2;
            }
        };

        nums.stream().map(fun);

        BinaryOperator<Integer> accumalator = new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer integer, Integer integer2) {
                return integer + integer2;
            }
        };

        int initialValue = 0;

        int i = nums.stream().reduce(initialValue, accumalator);

        System.out.println(i);


        //Converting stream to int using maptoInt function;

         int length = nums.stream().mapToInt(n -> n*10).sum();

        ArrayList<Integer> hugeData = new ArrayList<Integer>();

        for(int k = 0; k < 1000000; k++){
            hugeData.add(k);
        }

        long startParallel = System.currentTimeMillis();

        long finalSum = hugeData
                .parallelStream()
                .mapToInt(n -> n)
                .sum();

        long endParallel = System.currentTimeMillis();

        System.out.println("Time for parallel: " + (endParallel - startParallel) + " ms");

        long startSequence = System.currentTimeMillis();

        long finalSums = hugeData
                .parallelStream()
                .mapToInt(n -> n)
                .sum();

        long endSe = System.currentTimeMillis();

        System.out.println("Time for sEQUENCE: " + (endSe - startSequence) + " ms");

    }
}
