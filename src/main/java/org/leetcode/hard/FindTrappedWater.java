package org.leetcode.hard;

public class FindTrappedWater {
    private Integer waterTrapped(Integer height[]) {
        // need to use 2 pointers approach

        int totalWaterTrapped = 0;
        int leftPointerPos = 0;
        int rightPointerPos = height.length-1;
        int maxLeft = height[leftPointerPos];
        int maxRight = height[rightPointerPos];

        //Need to write logic to move pointers
        int currentHeight = height[0];

        while(maxLeft == 0) {
            leftPointerPos++;
            if(leftPointerPos == height.length){
                break;
            }
            maxLeft = height[leftPointerPos];
            currentHeight = maxLeft;
        }
        while(maxRight == 0) {
            rightPointerPos--;
            if(rightPointerPos < 0){
                break;
            }
            maxRight = height[rightPointerPos];
        }
        while(leftPointerPos < rightPointerPos) {
            if(maxLeft <= maxRight) {
                if(maxLeft >= currentHeight) {
                    totalWaterTrapped += maxLeft - currentHeight;
                }
                leftPointerPos++;
                if(height[leftPointerPos] > maxLeft)
                {
                    maxLeft = height[leftPointerPos];
                }
                currentHeight = height[leftPointerPos];
            }
            else {
                if(maxRight >= currentHeight) {
                    totalWaterTrapped += maxRight - currentHeight;
                }
                rightPointerPos--;
                if(height[rightPointerPos] > maxRight) {
                    maxRight = height[rightPointerPos];
                }
                currentHeight = height[rightPointerPos];
            }
        }
        System.out.println("Total water trapped: " + totalWaterTrapped);
        return totalWaterTrapped;
    }

    public static void main(String a[]) {
        Integer[] input = {0};
        new FindTrappedWater().waterTrapped(input);
    }
}
