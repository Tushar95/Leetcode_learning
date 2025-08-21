package org.leetcode.algorithms.sorting;

import java.util.Arrays;

public class QuickSort implements Sort{
    public int[] logic(int[] input) {
        if(input == null || input.length <= 1) {
            return input;
        }
        // select a pivot - for convenience select the last element
        int pivot = input[input.length-1];

        // start comparing pivot until all the items smaller than pivot are on it's left
        // and higher than it on it's right
        int i = 0, j = input.length-1;
        while(i<j) {
            if(pivot < input[i]) {
                input[j] = input[i];
                input[i] = input[j-1];
                input[j-1] = pivot;
                j--;
            }else{
                i++;
            }
        }
        if(input.length > 2) {
            int[] left = (j > 0) ? this.logic(Arrays.copyOfRange(input, 0, j)) : new int[]{input[j]};
            int[] right = !(j >= input.length-1) ? this.logic(Arrays.copyOfRange(input, j+1, input.length)) : new int[]{input[j]};
            return this.merge(left, right, !(j <= 0 || j >= input.length-1) ? pivot : null);
        }
        return input;
    }

    private int[] merge(int[] left, int right[], Integer pivot) {
        int i = 0, j = 0, k = 0;
        int[] merger = new int[left.length + right.length + ((pivot != null) ? 1 : 0)];

        // paste remaining
        while(i < left.length) merger[k++] = left[i++];
        if(pivot != null && k == left.length) {
            merger[k++] = pivot;
        }
        while(j < right.length) merger[k++] = right[j++];
        return merger;
    }

    public void quickSort(int[] input, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(input, low, high);
            quickSort(input, low, pivotIndex - 1);  // Sort left side
            quickSort(input, pivotIndex + 1, high); // Sort right side
        }
    }

    private int partition(int[] input, int low, int high) {
        int pivot = input[high];  // Choosing the last element as the pivot
        int i = low - 1; // Index for smaller elements

        for (int j = low; j < high; j++) {
            if (input[j] < pivot) {
                i++;
                swap(input, i, j);
            }
        }
        swap(input, i + 1, high);
        return i + 1; // Return the partition index
    }

    private void swap(int[] input, int i, int j) {
        int temp = input[i];
        input[i] = input[j];
        input[j] = temp;
    }

    public static void main(String[] a ) {
//        new QuickSort().sort(new int[]{99, 44, 6, 2, 1, 5, 63, 87, 283, 4, 0});

        QuickSort sorter = new QuickSort();
        int[] arr = {10, 7, 8, 9, 1, 5};
        sorter.quickSort(arr, 0, arr.length - 1);
        System.out.println("\nSorted array: " + Arrays.toString(arr));
    }
}
