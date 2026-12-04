package org.example.main.days;

import org.example.main.AdventOfCodeDay;
import org.example.main.DefaultDayRunner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day2 implements AdventOfCodeDay {
    public static void main(String[] args) {
        new DefaultDayRunner(new Day2()).runPart2();
    }

    @Override
    public int getDay() {
        return 2;
    }

    @Override
    public String part1(List<String> input) {
        Map<Character, Map<Character, Integer>> distances = new HashMap<>();
        char[] pattern = "roygbv".toCharArray();
        for (int i = 0; i < pattern.length; i++) {
            var currentMap = new HashMap<Character, Integer>();
            currentMap.put(pattern[i], pattern.length);
            distances.put(pattern[i], currentMap);

            for (int j = 1;  j < pattern.length; j++) {
                int charIdx = (i + j) %  pattern.length;
                currentMap.put(pattern[charIdx], j);
            }
        }

        char current = 'r';
        long count = 0;
        for(char ch: input.getFirst().toCharArray()) {
            count += distances.get(current).get(ch);
            current = ch;
        }
        return String.valueOf(count);
    }

    @Override
    public String part2(List<String> input) {
        Map<Character, Map<Character, Integer>> distances = new HashMap<>();
        char[] pattern = "roygbv".toCharArray();
        for (int i = 0; i < pattern.length; i++) {
            var currentMap = new HashMap<Character, Integer>();
            currentMap.put(pattern[i], pattern.length);
            distances.put(pattern[i], currentMap);

            for (int j = 1;  j < pattern.length; j++) {
                int charIdx = (i + j) %  pattern.length;
                currentMap.put(pattern[charIdx], j);
            }
        }
        String newPath = input.getFirst().chars()
                .mapToObj(i -> (char) i)
                .sorted((c1, c2) -> mapChar(c1) - mapChar(c2))
                .map(String::valueOf)
                .collect(Collectors.joining());

        char current = 'r';
        long count = 0;
        for(char ch: newPath.toCharArray()) {
            count += distances.get(current).get(ch);
            current = ch;
        }
        return String.valueOf(count);
    }
    private int mapChar(char ch) {
        return switch (ch) {
            case 'r' -> 0;
            case 'v' -> 1;
            case 'b' -> 2;
            case 'g' -> 3;
            case 'y' -> 4;
            case 'o' -> 5;
            default -> -1;
        };
    }
}
