package com.abusmac.math;

import com.abusmac.types.Triplet;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MathUtils {
    private static final int MAX_FACTORIAL_N = 10_000;

    /**
     * Exact values of n! that fit in a 64-bit signed long (0! through 20!).
     * Index corresponds to n (e.g., LONG_FACTORIALS[20] == 2432902008176640000L).
     */
    public static final long[] LONG_FACTORIALS = {
            1L,                         // 0!
            1L,                         // 1!
            2L,                         // 2!
            6L,                         // 3!
            24L,                        // 4!
            120L,                       // 5!
            720L,                       // 6!
            5_040L,                     // 7!
            40_320L,                    // 8!
            362_880L,                   // 9!
            3_628_800L,                 // 10!
            39_916_800L,                // 11!
            479_001_600L,               // 12! (Max int factorial)
            6_227_020_800L,             // 13!
            87_178_291_200L,            // 14!
            1_307_674_368_000L,         // 15!
            20_922_789_888_000L,        // 16!
            355_687_428_096_000L,       // 17!
            6_402_373_705_728_000L,     // 18!
            121_645_100_408_832_000L,   // 19!
            2_432_902_008_176_640_000L  // 20! (Max long factorial)
    };

    private MathUtils() {}

    public static <T extends Number> double findStandardDeviation(List<T> input, double mean) {
        double result = 0.0;

        double sum = 0.0;
        for (var i : input) {
            sum += Math.pow(i.doubleValue() - mean, 2);
        }

        result = Math.sqrt(sum / input.size());

        return result;
    }

    public static <T extends Number> double findMean(T sum, long size) {
        return size == 0 ? 0.0 : sum.doubleValue() / size;
    }

    public static double findMedianForLong(List<Long> input) {
        input.sort(Comparator.naturalOrder());

        double median = 0.0;
        int size = input.size();
        if (size >= 2) {
            if (size % 2 == 0)
                median = ((double) input.get(size / 2) + (double) input.get(size / 2 - 1)) / 2.0;
            else
                median = (double) input.get(size / 2);
        } else if (size == 1) {
            median = input.get(0);
        }

        return median;
    }

    public static double findMedianForDouble(List<Double> input) {
        input.sort(Comparator.comparingDouble(e -> e.doubleValue()));

        double median = 0.0;
        int size = input.size();
        if (size >= 2) {
            if (size % 2 == 0)
                median = (input.get(size / 2) + (double) input.get(size / 2 - 1)) / 2.0;
            else
                median = input.get(size / 2);
        } else if (size == 1) {
            median = input.get(0);
        }

        return median;
    }

    public static Triplet<String, String, String> calculateStats(List<Long> input) {
        input.sort(Comparator.naturalOrder());

        double medianForLong = findMedianForLong(input);

        return new Triplet<>(nanoToHumanReadableString(input.get(0)), nanoToHumanReadableString(input.get(input.size() - 1)), nanoToHumanReadableString(medianForLong));
    }

    public static String nanoToHumanReadableString(double durationInNs) {
        long seconds = (long) (durationInNs / 1_000_000_000L);
        long ms = (long) ((durationInNs % 1_000_000_000L) / 1_000_000L);
        long mu = (long) ((durationInNs % 1_000_000L) / 1_000L);
        long ns = (long) (durationInNs % 1_000L);

        StringBuilder formatBuilder = new StringBuilder();
        List<Object> args = new ArrayList<>();
        if(seconds > 0) {
            formatBuilder.append(String.format("%ds ", seconds));
            args.add(seconds);
        }

        if(ms > 0) {
            formatBuilder.append(String.format("%dms ", ms));
            args.add(ms);
        }

        if(mu > 0) {
            formatBuilder.append(String.format("%dµs ", mu));
            args.add(mu);
        }

        if(ns > 0) {
            formatBuilder.append(String.format("%dns ", ns));
            args.add(ns);
        }

        return String.format(formatBuilder.toString(), args.toArray());
    }

    public static long lookupFactorial(int n) {
        return LONG_FACTORIALS[n];
    }

    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }

        if (n > MAX_FACTORIAL_N) {
            throw new IllegalArgumentException(
                    "Input size " + n + " exceeds maximum allowed limit of " + MAX_FACTORIAL_N
            );
        }

        if (n < LONG_FACTORIALS.length) {
            return BigInteger.valueOf(LONG_FACTORIALS[n]);
        }

        // Start loop from 21 using 20! as the base
        BigInteger result = BigInteger.valueOf(LONG_FACTORIALS[20]);
        for (int i = 21; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }
}
