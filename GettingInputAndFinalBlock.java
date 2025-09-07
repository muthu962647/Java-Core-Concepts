package com.example.muthu.quiz_app.Excercices;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GettingInputAndFinalBlock {

    public static void main(String[] args) throws IOException {
//        Scanner sc = new Scanner(System.in);
//        String input = sc.nextLine();
//        System.out.println(input);
        BufferedReader bf = null;

        try{

            InputStreamReader in = new InputStreamReader(System.in);

            bf = new BufferedReader(in);

            String number = bf.readLine();

            System.out.println(Integer.parseInt(number));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }finally {
            bf.close();
        }

    }

}
