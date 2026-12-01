package com.abusmac.advent2026;

import com.abusmac.string.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.stream.Collectors;

public class Day1Part2 extends BaseDay {
    private static final Logger LOGGER = LoggerFactory.getLogger(Day1Part2.class);

    private final String input;
    private final boolean enableLogs;

    public Day1Part2(String input, boolean enableLogs) {
        this.input = input;
        this.enableLogs = enableLogs;
    }

    @Override
    public Number call() throws Exception {
        Map<Long, Long> countedDuplicateNumbers = StringUtils.splitIntoLongs(input)
                .stream()
                .collect(Collectors.groupingBy(Long::longValue, Collectors.counting()));

        return countedDuplicateNumbers.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue())
                .limit(3)
                .reduce(1L, (a, b) -> a * b.getKey(), (a, b) -> a * b);
    }
}
