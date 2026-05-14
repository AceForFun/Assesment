package org.example.assesment;

import static java.lang.System.out;

import java.util.ArrayList;
import java.util.List;

public class ExerciseFourThree {
    //Что будет выведено и почему?
    public static void main(String... args) {
        List<Integer> integerList = new ArrayList<>(List.of(1, 2));
        list(integerList);

        StringBuilder text = new StringBuilder("Hello world!");
        string(text);

        var message = "Java is the best";
        showTruth(message);

        out.println(integerList);
        out.println(text);
        out.println(message);
    }

    private static void list(List<Integer> list) {
        list.add(3);
        list.add(4);
    }

    private static void string(StringBuilder text) {
        text.append("New hello world!");
    }

    private static void showTruth(String message) {
        message = message + " - Absolutely";
    }
}