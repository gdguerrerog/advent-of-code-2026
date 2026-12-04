package org.example.main;

import java.util.List;

public class DefaultDayRunner implements DayRunner {

    private AdventOfCodeDay day;
    private InputReader reader;
    public DefaultDayRunner(AdventOfCodeDay day) {
        this.day = day;
        this.reader = new FileInputReader(day.getDay());
    }

    @Override
    public void runPart1(boolean test) {
        List<String> input = test ? reader.testInput() : reader.input();
        String output = this.day.part1(input);
        System.out.println(output);
        if (test) {
            String testOutput = reader.testOutput1();
            boolean matches = output.trim().equals((testOutput.trim()));
            System.out.println("Expected: " + testOutput);
            System.out.println("Matches: " + matches);
        }
    }

    @Override
    public void runPart2(boolean test) {
        List<String> input = test ? reader.testInput() : reader.input();
        String output = this.day.part2(input);
        System.out.println(output);
        if (test) {
            String testOutput = reader.testOutput2();
            boolean matches = output.trim().equals((testOutput.trim()));
            System.out.println("Matches: " + matches);
        }
    }

}
