package org.example.main.days;

import org.example.main.AdventOfCodeDay;
import org.example.main.DefaultDayRunner;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Day3 implements AdventOfCodeDay {
    public static void main(String[] args) {
        new DefaultDayRunner(new Day3()).runPart2();
    }

    @Override
    public int getDay() {
        return 3;
    }

    @Override
    public String part1(List<String> input) {
        long total = 0;
        char[][] trees = input.stream().map(String::toCharArray).toArray(char[][]::new);
        for (int i = 0; i < trees.length; i++) {
            for (int j = 0; j < trees[i].length; j++) {
                if (trees[i][j] != '#') continue;
                for (int k = 1; i + k < trees.length && j + k < trees[i + k].length; k++) {
                    if (trees[i + k][j + k] == '#' && trees[i][j + k] == '#' && trees[i + k][j] == '#') total++;
                }
            }
        }
        return String.valueOf(total);
    }

    @Override
    public String part2(List<String> input) {
        long total = 0;
        char[][] trees = input.stream().map(String::toCharArray).toArray(char[][]::new);
        for (int i = 0; i < trees.length; i++) {
            for (int j = 0; j < trees[i].length; j++) {
                if (trees[i][j] != '#') continue;
                for (int k = 0; i + k < trees.length; k++) {
                    for (int l = 1; j + l < trees[0].length; l++) {
                        int[] p1 = {i + k, j + l};
                        int[] p2 = {p1[0] + l, p1[1] - k};
                        int[] p3 = {p2[0] - k, p2[1] - l};
                        if (checkP(p1, trees) && checkP(p2, trees) && checkP(p3, trees)) total++;
                    }
                }
            }
        }
        return String.valueOf(total);
    }

    private boolean checkP(int[] p, char[][] trees) {
        return p[0] >= 0 &&  p[0] < trees.length && p[1] >= 0 && p[1] < trees[0].length && trees[p[0]][p[1]] == '#';
    }
}
