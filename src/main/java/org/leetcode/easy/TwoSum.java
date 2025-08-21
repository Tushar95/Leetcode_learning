package org.leetcode.easy;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    public int[] findTwoSum(int[] nums, int target) {
        if(nums.length <= 1) {
            return null;
        }
        HashMap<Integer, Integer> findTwoSumMap = new HashMap<>();
        for(int i =0; i < nums.length; i++) {
            if(findTwoSumMap.containsKey(nums[i])) {
                return new int[]{i, findTwoSumMap.get(nums[i])};
            }else {
                findTwoSumMap.put(target-nums[i], i);
            }
        }
        return null;
    }

    public static void main(String a[]) {
        int[] input = {2,7,11,15};
        System.out.printf("result: %s" , Arrays.toString(new TwoSum().findTwoSum(input, 9)));
    }
}
