package org.leetcode.easy;

public class ValidPalindrome1 {

    private boolean isValidSubPlaindrome(String s, int leftPointer, int rightPointer) {
        while(leftPointer <= rightPointer) {
            if(s.charAt(leftPointer) != s.charAt(rightPointer)) {
                return false;
            }
            leftPointer++;
            rightPointer--;
        }
        return true;
    }

    public boolean validPalindrome(String s) {

        if(s.length() <= 2) {
            return true;
        }

        int leftPointer = 0;
        int rightPointer = s.length()-1;
        while(leftPointer <= rightPointer) {
            if(s.charAt(leftPointer) != s.charAt(rightPointer)) {
                if(this.isValidSubPlaindrome(s, leftPointer+1, rightPointer) || this.isValidSubPlaindrome(s, leftPointer, rightPointer-1)) {
                    return true;
                }
                return false;
            }
            leftPointer++;
            rightPointer--;
        }

        return true;
    }

    public static void main(String a[]) {
        System.out.printf("Is valid palindrome: %b\n" , new ValidPalindrome1().validPalindrome("abc"));
    }
}
