package org.leetcode.algorithms.sorting;

public interface Sort {

    /**
     * write logic as per the algorithm
     * @param input
     * @return sorted input
     */
    int[] logic(int input[]);

    default int[] sort(int[] input){
        System.out.printf("Before sorting: ");
        for(int in : input) {
            System.out.printf("%d -> " , in);
        }
        input = this.logic(input);
        System.out.printf("\nAfter sorting:  ");
        for(int in : input) {
            System.out.printf("%d -> " , in);
        }
        return input;
    }
}
