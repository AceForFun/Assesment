package org.example.assesment;

import org.testng.annotations.Test;

public class ExerciseTwoTwo {
    @Test
    public void test() {
        methodA();
    }

    void methodA() {
        System.out.println("A");
        methodB();
        methodC();
    }

    void methodB() {
        System.out.println("B");
        methodC();
        methodD();
        methodE();
    }

    void methodC() {
        System.out.println("C");
    }

    void methodD() {
        System.out.println("D");
        try {
            int a = 1 / 0;
        } catch (Exception e) {
            System.out.println("Арифметическая ошибка");
        }
    }

    void methodE() {
        System.out.println("E");
    }
}
