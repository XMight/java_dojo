package com.abusmac.advent2026;

import com.abusmac.io.InputOutputUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class Day1Test {
    private static final String DEFAULT_INPUT = "57\n" +
            "57\n" +
            "55\n" +
            "57\n" +
            "76\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "43\n" +
            "78\n" +
            "43\n" +
            "76\n" +
            "43\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "57\n" +
            "76\n" +
            "43\n" +
            "43\n" +
            "76";
    @Test
    void testDefault() throws Exception {
        Day1 d1 = new Day1(DEFAULT_INPUT, false);
        Number result = d1.call();

        Assertions.assertEquals(186276,  result.longValue());
    }

    @Test
    void testInput() throws Exception {
        String fileData = InputOutputUtils.readResourceFileData("advent2026/day1.txt");

        Day1 d1 = new Day1(fileData, false);
        Number result = d1.call();

        Assertions.assertEquals(609261609L,  result.longValue());
    }

    @Test
    void testDefaultPart2() throws Exception {
        Day1Part2 d1 = new Day1Part2(DEFAULT_INPUT, false);
        Number result = d1.call();

        Assertions.assertEquals(193050,  result.longValue());
    }

    @Test
    void testInputPart2() throws Exception {
        String fileData = InputOutputUtils.readResourceFileData("advent2026/day1.txt");

        Day1Part2 d1 = new Day1Part2(fileData, false);
        Number result = d1.call();

        Assertions.assertEquals(609261609L,  result.longValue());
    }
}