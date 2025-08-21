package org.leetcode.medium;

import java.util.*;

public class MinRemoveToMakeValid {

    public String minRemoveToMakeValid(String s) {

        Stack<Integer> invalidOpenParenthesisIndex = new Stack<>();
        Set<Integer> invalidClosedParenthesisIndex = new HashSet<>();
        // easy to be used instead of writing s.charAt(index) for every character
        int i = 0;
        for(char ch : s.toCharArray())
        {
            if(ch == '(') {
                invalidOpenParenthesisIndex.push(i);
            }else if(ch == ')'){
                if(invalidOpenParenthesisIndex.isEmpty()) {
                    invalidClosedParenthesisIndex.add(i);
                }else {
                    invalidOpenParenthesisIndex.pop();
                }
            }
            i++;
        }
        StringBuilder validString = new StringBuilder();
        while(!invalidOpenParenthesisIndex.isEmpty()) {
            invalidClosedParenthesisIndex.add(invalidOpenParenthesisIndex.pop());
        }
        for(int in = 0; in < s.length(); in++) {
            if(!invalidClosedParenthesisIndex.contains(in)) {
                validString.append(s.charAt(in));
            }
        }
        return validString.toString();
    }

    public static void main(String a[]) {
        System.out.printf("\n String after removing extra parenthesis: %s", new MinRemoveToMakeValid().minRemoveToMakeValid("lee(t(c)o)de)"));
    }

}
