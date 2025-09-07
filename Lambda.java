package com.example.muthu.quiz_app.Excercices;

@java.lang.FunctionalInterface
interface Hen {
    void sounds();
}

@java.lang.FunctionalInterface
interface BirdCharacter {
    void sounds(String sound);
}

public class Lambda {
    public static void main(String[] args) {
        Hen hen = () -> System.out.println("Kho kho khroee");
        Hen hen2 = () -> {
            System.out.println("Kho kho khroee 2");
        };

        hen.sounds();
        hen2.sounds();

        String soundOfEagle = "Keww!!..";
        BirdCharacter eagle = (sound) -> System.out.println(sound);
        eagle.sounds(soundOfEagle);
    }
}
