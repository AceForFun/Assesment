package org.example.assesment;

import static java.lang.System.out;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

public class ExerciseFour {
    //Какой результат выполнения main
    @Getter
    String name;

    ExerciseFour(String name) {
        this.name = name;
    }

    public static void main(String... args) {
        Map<ExerciseFour, String> map = new HashMap<>();
        map.put(new ExerciseFour("Hello World"), "1");
        map.put(new ExerciseFour("Hello World"), "2");
        map.entrySet().iterator().forEachRemaining(iteration ->
                out.printf("%s - %s%n", iteration.getKey().getName(), iteration.getValue()));
    }
}