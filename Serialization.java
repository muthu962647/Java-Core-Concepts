package com.example.muthu.quiz_app.Excercices;

import com.example.muthu.quiz_app.entity.Student;

import java.io.*;

public class Serialization implements Serializable {

    public static void main(String[] args) throws IOException {
        File file = new File("src/main/resources/sample.txt");

        Student student = new Student();
        student.setFirstName("Muthu");
        student.setLastName("Kumar");

        if(!file.exists()){
            if(file.createNewFile()){
                ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file));
                outputStream.writeObject(student);
                System.out.println("Success");
            }
        }
    }
}
