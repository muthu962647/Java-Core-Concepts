package com.example.muthu.quiz_app.Excercices;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Students implements Comparable<Students>{
    private String name;
    private int age;

    public Students(String name, int age){
        this.age = age;
        this.name = name;
    }

    @Override
    public int compareTo(Students that){
       return  this.age > that.age ? 1 : -1 ;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

}

public class ComparatorAndComparable {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(22);
        nums.add(91);
        nums.add(36);
        nums.add(85);

        Comparator<Integer> comparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer i, Integer j) {
                if( i%10 > j%10 ){
                    return 1;
                }else {
                    return -1;
                }
            }
        };

//      Comparator<Integer> comparator = ( i,  j) -> i%10 > j%10 ? 1 : -1 Simplest form

        Collections.sort(nums,comparator);
        System.out.println(nums);

        ArrayList<Students> students = new ArrayList<Students>();
        students.add(new Students("muthu", 23));
        students.add(new Students("Kumar", 34));
        students.add(new Students("Bala", 18));

        Collections.sort(students);

        for(Students student: students){
            System.out.println(student.getName() + " " + student.getAge());
        }
    }
}
