package org.leetcode.medium;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String input) {
        if(input.length() == 0) {
            return 0;
        }
        if(input.length() == 1) {
            return 1;
        }
        int leftPointer = 0;
        int rightPointer= 0;
        HashMap<Character, Integer> charMap = new HashMap<>();
        int tempMaxCount = 0;
        int maxSubstringCount = 0;

        // Loop to find MaxSubstring using Slidingwindow pattern
        while(rightPointer < input.length()) {
            if(!charMap.containsKey(input.charAt(rightPointer))) {
                charMap.put(input.charAt(rightPointer), rightPointer);
            }else {
                if(charMap.get(input.charAt(rightPointer)) >= leftPointer) {
                    tempMaxCount = rightPointer-leftPointer;
                    maxSubstringCount = Math.max(maxSubstringCount, tempMaxCount);
                    leftPointer = charMap.get(input.charAt(rightPointer))+1;
                    charMap.put(input.charAt(rightPointer), rightPointer);
                }else {
                    charMap.put(input.charAt(rightPointer), rightPointer);
                }
            }
            rightPointer++;
        }
        maxSubstringCount = Math.max(maxSubstringCount, (rightPointer-leftPointer));
        return maxSubstringCount;
    }

    public static void main(String a[]) {
        System.out.printf("MaxSubstring: %d" , new LongestSubstringWithoutRepeatingCharacters().lengthOfLongestSubstring("abb"));
    }
}
