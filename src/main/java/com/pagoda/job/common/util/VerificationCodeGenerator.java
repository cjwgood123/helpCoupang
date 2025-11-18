package com.pagoda.job.common.util;

import java.util.Random;

public class VerificationCodeGenerator {

    public static String generateVerificationCode(int length) {
        Random random = new Random();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < length; i++) {
            code.append(random.nextInt(10)); // 0부터 9까지의 랜덤한 숫자
        }

        return code.toString();
    }
}
