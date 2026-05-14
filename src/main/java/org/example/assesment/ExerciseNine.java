package org.example.assesment;

import static java.lang.System.out;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ExerciseNine {
    //Тест должен выполнить 14 строку в многопоточности,
    // а потом перейти в один поток и выполнять метод waitParallelThread поочереди
    @ParameterizedTest
    @CsvSource({"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"})
    void test(Integer number) throws InterruptedException {
        out.println(number);
        //waitParallelThread()
    }

    private void waitParallelThread(){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
