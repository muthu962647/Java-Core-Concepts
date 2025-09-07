package com.example.muthu.quiz_app.Excercices;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(() -> {
            for (int i = 0; i < 10; i++){
                System.out.println("Muthu check : "+ i);
            }
        });

    }
}
