package com.example.muthu.quiz_app.Excercices;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileOperations {


    public static void main(String[] args) throws IOException {

        Path paths = Paths.get("target/sample.txt");

        List<String> lines = Files.readAllLines(paths);
        for(String line: lines){
            System.out.println("Line : "+ line);
        }
    }
}
