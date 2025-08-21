package org.leetcode.easy;

class ValidPalindrome {

    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        if(s.length() < 3) {
            return true;
        }
        while(left <= right) {
            if(s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
                continue;
            }else {
                if(s.charAt(left+1) == s.charAt(right)) {
                    if(validPalindrome(s.substring(left+1, right))) {
                        return true;
                    }
                }
                if(s.charAt(left) == s.charAt(right-1)) {
                    if(validPalindrome(s.substring(left, right-1))) {
                        return true;
                    }
                }
                return false;
            }
        }
        if(left >= right) {
            return true;
        }
        System.out.printf("last indexes checked, left: %d, right: %d", left, right);
        return false;
    }

    public static void main(String args[]) {
        System.out.println(new ValidPalindrome().validPalindrome("aguokepatgbnvfqmgmlcupuufxoohdfpgjdmysgvhmvffcnqxjjxqncffvmhvgsymdjgpfdhooxfuupuculmgmqfvnbgtapekouga"));
    }

}
