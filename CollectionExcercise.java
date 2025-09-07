package com.example.muthu.quiz_app.Excercices;

import java.util.*;

public class CollectionExcercise {

    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<Integer>();

        numbers.add(1);
        numbers.add(3);
        numbers.add(8);
        numbers.add(24);

        System.out.println(numbers);

        Set<Integer> nums = new HashSet<>();
        nums.add(10);
        nums.add(30);

        System.out.println(nums);

        Set<Integer> result = new TreeSet<>();
        result.add(99);
        result.add(30);

        System.out.println(result);

        Iterator<Integer> values = numbers.iterator();

        while (values.hasNext() )
            System.out.println(values.next());

        Map<String , Integer> marks = new HashMap<String,Integer>();

        marks.put("Muthu", 100);
        marks.put("Kumar", 150);
        marks.put("Raja", 320);

        Set<String> keys = marks.keySet();

        for(String key :keys){
            System.out.println(key + " : " + marks.get(key));
        }

    }
}
