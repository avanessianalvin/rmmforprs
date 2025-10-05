package com.sian.mm;

import java.util.Arrays;

public class MyMath {
    public static double average(int[] nums){
        return Arrays.stream(nums).average().getAsDouble();
    }

    public static double average(double[] nums){
        return Arrays.stream(nums).average().getAsDouble();
    }
}
