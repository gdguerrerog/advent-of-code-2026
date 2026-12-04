package org.example.main;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileInputReader implements InputReader {

    public static final String FOLDER_NAME = "days";
    public static final String INPUT_PREFIX = "input";
    public static final String TEST_INPUT_PREFIX = "test";
    public static final String TEST_OUTPUT_PREFIX = "test_output";

    private final int day;

    private final ClassLoader classloader;
    public FileInputReader(int day) {
        this.day = day;
        classloader = Thread.currentThread().getContextClassLoader();
    }

    private List<String> getFileLines(String path) {
        try (InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream(path)) {

            return new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8)
            ).lines().toList();
        } catch (Exception ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    private String getFile(String path) {
        try (InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream(path)) {

            return new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8)
            ).readAllAsString();
        } catch (Exception ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    public List<String> input() {
        return getFileLines(FOLDER_NAME + "/" + day + "/" + INPUT_PREFIX + ".txt");
    }

    @Override
    public List<String> testInput() {
        return getFileLines( FOLDER_NAME + "/" + day + "/" + TEST_INPUT_PREFIX + ".txt");
    }

    @Override
    public String testOutput1() {
        return getFile(FOLDER_NAME + "/" + day + "/" + TEST_OUTPUT_PREFIX + "1.txt");
    }

    @Override
    public String testOutput2() {
        return getFile(FOLDER_NAME + "/" + day + "/" + TEST_OUTPUT_PREFIX + "2.txt");
    }
}
