package org.leetcode.algorithms.sorting;

import java.util.Arrays;

public class MergeSort implements Sort{
    public int[] logic(int[] input) {
        if (input == null || input.length <= 1) {
            return input; // Base case: Already sorted
        }

        // Splitting the array using Arrays.copyOfRange()
        int mid = input.length / 2;
        int[] left = Arrays.copyOfRange(input, 0, mid);
        int[] right = Arrays.copyOfRange(input, mid, input.length);

        // Recursive sort
        left = logic(left);
        right = logic(right);

        // Merging sorted halves
        return merge(left, right);
    }

    private int[] merge(int[] left, int[] right) {
        int[] merged = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        // Merge two sorted arrays
        while (i < left.length && j < right.length) {
            merged[k++] = (left[i] < right[j]) ? left[i++] : right[j++];
        }

        // Copy remaining elements from left or right
        while (i < left.length) merged[k++] = left[i++];
        while (j < right.length) merged[k++] = right[j++];

        return merged;
    }

    public static void main(String a[]) {
        new MergeSort().sort(new int[] {6,63,87,0,4,5});
    }
}
