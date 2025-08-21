package org.leetcode.algorithms.sorting;

public class InsertionSort implements Sort{

    public int[] logic(int[] input) {

        for(int order = 1; order < input.length; order++) {
            int key = input[order];
            int count = order;
            while(count > 0 && input[count -1] > key){
                input[count] = input[count-1];
                count--;
            }
            input[count] = key;
        }
        return input;
    }

    public static void main(String a[]) {
        new InsertionSort().sort(new int[]{99, 44, 6, 2, 1, 5, 63, 87, 283, 4, 0});
    }
}
