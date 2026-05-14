package org.example.assesment;

import static java.lang.System.out;

import lombok.Getter;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ExerciseEight {
    //Запустить новый параметризованный кейс в новом потоке и сделать сравнение значение number+1
    @ParameterizedTest
    @CsvSource({"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"})
    void test(Integer number) throws InterruptedException {
/*        var a = new ConsumerInternalNext(number);
        Thread threadA = new Thread(a);
        threadA.start();

        threadA.join();
        assertEquals(number + 1, a.getNumber());*/
    }

    static class ConsumerInternalNext implements Runnable {
        @Getter
        private int number;

        ConsumerInternalNext(Integer number) {
            this.number = number;
        }

        @Override
        public void run() {
            number++;
            out.println(number);
        }
    }
}
