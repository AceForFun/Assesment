package org.example.assesment;

import java.util.ArrayList;
import java.util.List;
import org.testng.annotations.Test;

public class ExerciseFive {
    public class Parent {
        public void methodA() {
            System.out.println("Class2: A");
        }
        public void methodC() {
            System.out.println("Class2: C");
        }
    }
    public class Child extends Parent {
        @Override
        public void methodA() {
            System.out.println("Class3: A");
        }
        public void methodB() {
            System.out.println("Class3: B");
        }
    }

    @Test
    void call() {
        var obj1 = new Parent();
        obj1.methodA();
        obj1.methodC();

        var obj2 = new Child();
        obj2.methodA();
        obj2.methodB();
        obj2.methodC();

        List<Parent> objects = new ArrayList<>();
        objects.add(obj1);
        objects.add(obj2);
        Parent obj3 = objects.get(1);

        System.out.println("obj2 == obj3" + (obj2 == obj3));
        obj2.methodB();
        //Почему ошибка, хотя obj2 и obj3 ссылаются на один объект
        //obj3.methodB();
    }
}

