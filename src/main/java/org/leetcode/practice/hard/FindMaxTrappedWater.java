package org.leetcode.practice.hard;

public class FindMaxTrappedWater {

    public int trap(int[] height) {
        int maxWater = 0;
        int left = 0;
        int right = height.length-1;
        int maxLeft = 0;
        int maxRight = 0;
        // Formulae used - Math.min(maxLeft, maxRight) - currentHeight
        while(left < right) {
            if(height[left] <= height[right]) {
                if(height[left] >= maxLeft) {
                    maxLeft = height[left];
                } else {
                    maxWater += maxLeft - height[left];
                }
                left++;
            } else {
                if(height[right] >= maxRight) {
                    maxRight = height[right];
                } else {
                    maxWater += maxRight - height[right];
                }

                right--;
            }
        }
        return maxWater;
    }

    public static void main(String a[]) {
        System.out.printf("result: %d \n", new FindMaxTrappedWater().trap(new int[]{
                5,4,1,2}));
    }

}
