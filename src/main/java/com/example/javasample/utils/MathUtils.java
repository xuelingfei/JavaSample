package com.example.javasample.utils;

/**
 * MathUtils
 *
 * @author Kylin
 */
public class MathUtils {

    // 幂运算
    public static double pow(Number base, Number exponent) {
        return Math.pow(base.doubleValue(), exponent.doubleValue());
    }

}
