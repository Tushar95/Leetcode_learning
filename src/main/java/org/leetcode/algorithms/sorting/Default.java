package org.leetcode.algorithms.sorting;

import java.util.Arrays;
import java.util.Collections;

public class Default {
    public static void main(String a[]) {
        int[] basket = new int[]{2,65,34,2,1,7,8};
        Arrays.sort(basket);
        for(int num : basket) {
            System.out.printf("%d ->", num);
        }
    }
}
