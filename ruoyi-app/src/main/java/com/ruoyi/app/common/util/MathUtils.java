package com.ruoyi.app.common.util;

import java.util.Random;

/**
 * @Description 公共方法
 * @Author i
 * @Date 2024/6/20 20:10
 */
public class MathUtils {

    /**
     * 生成指定长度随机字符串
     *
     * @param length     指定长度
     * @param onlyNumber 是否只有数字
     * @return 随机字符串
     */
    public static String generateRandomString(int length, Boolean onlyNumber) {
        String characters;
        if (onlyNumber) {
            characters = "0123456789";
        } else {
            characters = "abcdefghijklmnopqrstuvwxyz0123456789";
        }
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(characters.length());
            char randomChar = characters.charAt(randomIndex);
            stringBuilder.append(randomChar);
        }

        return stringBuilder.toString();
    }

    /**
     * 生成指定长度随机字符串（包含字母）
     *
     * @param length     指定长度
     * @return 随机字符串
     */
    public static String generateRandomString(int length) {
        return generateRandomString(length, false);
    }

}