package org.example.main;

import java.util.List;

public class DayTemplate implements AdventOfCodeDay {
    public static void main(String[] args) {
        new DefaultDayRunner(new DayTemplate()).runPart1();
    }

    @Override
    public int getDay() {
        return 1;
    }

    @Override
    public String part1(List<String> input) {
        return "";
    }

    @Override
    public String part2(List<String> input) {
        return "";
    }
}
