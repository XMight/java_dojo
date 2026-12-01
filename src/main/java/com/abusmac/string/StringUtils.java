package com.abusmac.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringUtils {
    public static List<String> splitIntoSameLengthNumbers(String s, int len, int splitLen) {
        List<String> result = new ArrayList<>();

        char[] charArray = s.toCharArray();

        for (int i = 0; i < len; i += splitLen) {
            String number = "";
            for (int k = 0; k < splitLen && k + i < len; k++) {
                number += charArray[i + k];
            }

            result.add(number);
        }

        return result;
    }

    public static List<Long> splitIntoLongs(String input) {
        String[] lines = input.split("\n");

        return Arrays.stream(lines).map(Long::valueOf).toList();
    }
}
