package org.example.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.testng.annotations.Test;

public class ExerciseThreeTwo {
    //Необходимо скопировать animalOne в animalTwo (используя паттерн прототип)
    @Test
    public void verifyTestThreeTwo() {
        var animalOne = new Animal(8, "Черный", "Шарик", "Заводской", "Иванов");
/*        var animalTwo = ?;
        animalTwo.setColor("Белый");
        animalOne.print();
        animalTwo.print();*/
    }

    @Getter
    @Setter
    @AllArgsConstructor
    private static class Animal {
        private int size;
        private String color;
        private String name;
        private String zoo;
        private String zooKeeper;

        public void print() {
            System.out.printf("%d, %s, %s, %s, %s%n", size, color, name, zoo, zooKeeper);
        }
    }
}
