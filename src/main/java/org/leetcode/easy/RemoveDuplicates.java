package org.leetcode.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 1) {
            return 1;
        }else if(nums.length == 0) {
            return 0;
        }
        int left = nums[0];
        int count = 1;
        ArrayList<Integer> output = new ArrayList<>(List.of(left));
//        output.add(left);
        for(int i = 1; i < nums.length; i++) {
            if(left == nums[i]) {
                continue;
            }else{
                left = nums[i];
                output.add(left);
                count++;
            }
        }
        System.out.println(output);
        return count;
    }

    public static void main(String a[]) {
        System.out.printf("result: %d" , new RemoveDuplicates().removeDuplicates(new int[]{1,1,2}));
    }
}
