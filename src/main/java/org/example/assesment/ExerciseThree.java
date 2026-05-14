package org.example.assesment;

import org.testng.annotations.Test;

public class ExerciseThree {
    //Какой результат теста verifyTestTwo и почему?
    @Test
    public void verifyTestTwoOne() {
        var a = "1";
        var b = "1";
        var c = new String("1");
        var d = new String("1");
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(c == d);
        System.out.println(a.equals(c));
        System.out.println(c.equals(d));
    }
}
