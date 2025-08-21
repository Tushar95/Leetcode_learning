package org.leetcode.easy;

class IsPalindrome {

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = 0;
        int stringLength = s.length();
        if(stringLength == 0 || stringLength == 1) {
            return true;
        }
        // removing alphanumeric character
        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        // updated string length
        stringLength = s.length();
        if(stringLength%2 == 0){
            left = (stringLength/2)-1;
            right = stringLength/2;
        }else {
            left = (stringLength/2);
            right = left;
        }
        while(left >= 0 && right <= stringLength-1 && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        if(left < 0) {
            return true;
        }
        return false;
    }

    public static void main(String args[]) {
//        System.out.println(new IsPalindrome().isPalindrome("aba"));
        System.out.println(new IsPalindrome().isPalindrome("A man, a plan, a canal: Panama"));
    }

}
