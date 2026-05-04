package org.example;

import java.util.Arrays;
import java.util.stream.Stream;
import org.testng.annotations.Test;

public class ExerciseSix {
    //Какой результат теста verifyTestSixOne и почему?
    private final int[] array = {1, 2, 3, 4, 5, 6};

    @Test
    public void verifyTestSixOne() {
        array[3] = 10;
        System.out.println(Arrays.toString(array));
    }









    @Test
    void test1() {
        String str = "Hello World!";
        String formatted = str.indent(4);
        System.out.println(str);
        System.out.println(formatted);
    }














    @Test
    void test2() {
        String str = "\\tHello\\n\\tWorld!";
        System.out.println(str);
        System.out.println(str.translateEscapes());
    }













    @Test
    void test3() {
        Stream.of("hello", "world")
                .<Character>mapMulti((str, sink) -> {
                    for (char c : str.toCharArray()) {
                        sink.accept(c);
                    }
                }).forEach(System.out::println);
    }













    private final ClassA classA = new ClassA();
    @Test
    public void verifyTestSixTwo() {
        classA.setNumber(10);
        System.out.println(classA.getNumber());
    }

    //Какой результат теста verifyTestSixTwo и почему?
    private class ClassA {
        private int number = 5;

        public int getNumber() {
            return this.number;
        }

        public void setNumber(int number) {
            this.number = number;
        }
    }
}
