package org.example.main;

public interface DayRunner {

    void runPart1(boolean test);
    default void runPart1() {
        runPart1(false);
    }
    void runPart2(boolean test);

    default void runPart2() {
        runPart2(false);
    }

}
