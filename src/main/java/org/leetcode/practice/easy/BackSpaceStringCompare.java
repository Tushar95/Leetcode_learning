package org.leetcode.practice.easy;

public class BackSpaceStringCompare {
    public static boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {
            i = getNextValidIndex(s, i);
            j = getNextValidIndex(t, j);

            if (i < 0 && j < 0) {
                return true;  // Both strings have been processed and are equal
            }
            if (i < 0 || j < 0 || s.charAt(i) != t.charAt(j)) {
                return false;  // One string is longer, or characters don't match
            }
            i--;
            j--;
        }

        return true;
    }

    private static int getNextValidIndex(String str, int index) {
        int skip = 0;
        while (index >= 0) {
            if (str.charAt(index) == '#') {
                skip++;
            } else if (skip > 0) {
                skip--;
            } else {
                break;
            }
            index--;
        }
        return index;
    }

    public static void main(String[] args) {
        System.out.println(backspaceCompare("ab#c", "ad#c"));  // true
        System.out.println(backspaceCompare("ab##", "c#d#"));  // true
        System.out.println(backspaceCompare("a#c", "b"));      // false
    }
}
