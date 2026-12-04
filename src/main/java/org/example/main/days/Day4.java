package org.example.main.days;

import org.example.main.AdventOfCodeDay;
import org.example.main.DefaultDayRunner;

import java.util.LinkedList;
import java.util.List;

public class Day4 implements AdventOfCodeDay {
    public static void main(String[] args) {
        new DefaultDayRunner(new Day4()).runPart2();
    }

    @Override
    public int getDay() {
        return 4;
    }

    @Override
    public String part1(List<String> input) {
        long total = 0;
        for(String str: input) {
            List<StringBuffer> validPrefix = new LinkedList<>();
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                List<StringBuffer> newPrefix = new LinkedList<>();
                for (StringBuffer prefix: validPrefix) {
                    char newCh = prefix.charAt(i % prefix.length());
                    if (ch == '?') newPrefix.add(prefix);
                    else if (newCh == '?') {
                        prefix.setCharAt(i % prefix.length(), ch);
                        newPrefix.add(prefix);
                    }
                    else if (newCh == ch) newPrefix.add(prefix);
                }
                newPrefix.add(new StringBuffer(str.substring(0, i + 1)));
                validPrefix = newPrefix;
            }
//            System.out.println(str);
//            System.out.println(validPrefix);
            total += validPrefix.getFirst().length();
        }

        return String.valueOf(total);
    }

    @Override
    public String part2(List<String> input) {
        String str = String.join("", input);
        List<StringBuffer> validPrefix = new LinkedList<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            List<StringBuffer> newPrefix = new LinkedList<>();
            for (StringBuffer prefix: validPrefix) {
                char newCh = prefix.charAt(i % prefix.length());
                if (ch == '?') newPrefix.add(prefix);
                else if (newCh == '?') {
                    prefix.setCharAt(i % prefix.length(), ch);
                    newPrefix.add(prefix);
                }
                else if (newCh == ch) newPrefix.add(prefix);
            }
            newPrefix.add(new StringBuffer(str.substring(0, i + 1)));
            validPrefix = newPrefix;
        }
        return String.valueOf(validPrefix.getFirst().length());
    }
}
