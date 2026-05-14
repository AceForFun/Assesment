package org.example.assesment;

import org.testng.annotations.Test;

public class ExerciseTwo {
    //Какой результат теста verifyTestOne и почему?
    public static final String THIS_IS = "This is ";

    @Test
    public void verifyTestOne() {
        var color = Color.RED;
        switch (color) {
            case RED:
                System.out.println(THIS_IS + "RED");
            case BLUE:
                System.out.println(THIS_IS + "BLUE");
            case WHITE:
                System.out.println(THIS_IS + "WHITE");
        }
    }

    public enum Color {
        RED,
        BLUE,
        WHITE
    }
}
