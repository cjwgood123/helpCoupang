package com.pagoda.job.common.util;

public class MaskingUtil {
    public static String maskMiddleThree(String input) {
        if (input == null || input.length() <= 3) {
            return input;
        }
        int length = input.length();
        int startMask = (length - 3) / 2;
        int endMask = startMask + 3;
        StringBuilder masked = new StringBuilder(input);
        for (int i = startMask; i < endMask; i++) {
            masked.setCharAt(i, '*');
        }
        return masked.toString();
    }
}