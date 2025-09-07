package com.example.muthu.quiz_app.Excercices;

import com.example.muthu.quiz_app.entity.Student;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.util.SerializationUtils;

public class SerializationClonning {

    public static void main(String[] args) throws JsonProcessingException {
        Student s1 = Student.builder()
                .firstName("Muthukumar")
                .build();
        Student s2 = SerializationUtils.clone(s1);

        //using GSON
        Gson gson = new Gson();
        Student s3 = gson.fromJson(gson.toJson(s1), Student.class);

        //using
        ObjectMapper mapper = new ObjectMapper();
        Student s4 = mapper.readValue(mapper.writeValueAsString(s1), Student.class);

        System.out.println(s1.equals(s4));
        System.out.println(s1 == s4);
    }
}
