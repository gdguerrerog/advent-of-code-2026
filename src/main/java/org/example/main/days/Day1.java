package org.example.main.days;

import org.example.main.AdventOfCodeDay;
import org.example.main.DefaultDayRunner;

import java.util.*;

public class Day1 implements AdventOfCodeDay {
    public static void main(String[] args) {
        new DefaultDayRunner(new Day1()).runPart2();
    }

    @Override
    public int getDay() {
        return 1;
    }

    @Override
    public String part1(List<String> input) {
        SortedMap<Integer, Integer> count = new TreeMap<>();
        input.stream().map(Integer::parseInt).forEach(i -> count.merge(i,1, Integer::sum));

        var result = count.entrySet().stream()
                .sorted(Map.Entry.comparingByValue((a, b) -> b - a))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        return result.toString();
    }

    @Override
    public String part2(List<String> input) {
        SortedMap<Integer, Integer> count = new TreeMap<>();
        input.stream().map(Integer::parseInt).forEach(i -> count.merge(i,1, Integer::sum));

        var result = count.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        return result.toString();
    }

}
