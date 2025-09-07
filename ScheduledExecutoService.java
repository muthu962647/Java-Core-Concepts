package com.example.muthu.quiz_app.Excercices;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutoService {


    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            System.out.println("Running");
        };

        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);

        scheduledExecutorService.scheduleAtFixedRate(task, 1 , 2, TimeUnit.SECONDS);

        Thread.sleep(10000);

        scheduledExecutorService.shutdown();
    }

}
