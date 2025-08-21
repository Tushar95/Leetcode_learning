package org.leetcode.medium;

public class FindMaxArea {
    public int maxArea(int[] height) {
        if(height.length <= 1) {
            return 0;
        }

        int left = 0;
        int right = height.length-1;
        // Always write formulae first - min(a,b) * (a[i]-b[i])
        // Here min of the two pointers matter so move the minimum value among the two pointers
        int maxArea = 0;
        while (left < right) {
            int temp = (Math.min(height[left], height[right]))*(Math.abs(right-left));
            if(temp > maxArea) {
                maxArea = temp;
            }
            if(height[left] > height[right]) {
                right--;
            }else {
                left++;
            }
        }
        return maxArea;
    }

    public static void main(String a[]) {
        System.out.println(new FindMaxArea().maxArea(new int[]{1,8,6,2,5,4,8,3,7}));
    }
}
