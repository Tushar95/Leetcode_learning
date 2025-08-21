package org.leetcode.medium;

import java.util.*;

class FindSubString {

    private int lengthOfLongestSubstring(String input) {
        // sliding window technique
        int left = 0;
        int right = 0;
        int maxLength = 0;
        int prevMaxLength = 0;
        Map<Character, Integer> charPointer = new HashMap<>();
        while(left <= right && right< input.length()) {
            // write logic for moving window
            if(charPointer.containsKey(input.charAt(right)) && charPointer.get(input.charAt(right)) >= left) {
                if(maxLength > prevMaxLength) {
                    prevMaxLength = maxLength;
                }
                left = charPointer.get(input.charAt(right)) + 1;
                maxLength = (right > left ? (right-left) + 1 : 1);
            }else {
                maxLength++;
            }
            charPointer.put(input.charAt(right), right);
            right++;

        }
        if(maxLength > prevMaxLength) {
            prevMaxLength = maxLength;
        }
        return prevMaxLength;
    }

    public static void main(String args[]) {
        System.out.println(new FindSubString().lengthOfLongestSubstring("dvdf"));
    }

}
