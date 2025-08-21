package org.leetcode.medium;

public class FindMinimumNumberFlipOperationBinaryArray {
    public int minOperations(int[] nums) {

        int count = 0;
        int leftPointer = 0;
        if(nums.length < 3) {
            return -1;
        }

        while(leftPointer < nums.length) {
            if(nums[leftPointer] == 0) {
                if(leftPointer >= nums.length-2) {
                    return -1;
                }
                nums[leftPointer]++;
                if(leftPointer+1 < nums.length) {
                    nums[leftPointer+1] = nums[leftPointer+1] ^ 1;
                }
                if(leftPointer+2 < nums.length) {
                    nums[leftPointer+2] = nums[leftPointer+2] ^ 1;
                }
                count++;
            }
            leftPointer++;
        }

        return count;
    }

    public static void main(String a[]) {
        System.out.printf("Number of operations: %d" , new FindMinimumNumberFlipOperationBinaryArray().minOperations(new int[]{0,1,1,1}));
    }
}
