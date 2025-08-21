package org.leetcode.easy;

import java.util.Stack;

public class ValidParenthesis {

    public boolean isValid(String s) {
        Stack<Character> charStack = new Stack<>();
        if(s == null || s.length() %2 != 0) {
            return false;
        }

        for(char ch : s.toCharArray()) {
            switch(ch) {
                case '(':
                    charStack.push(')');
                    break;
                case '{':
                    charStack.push('}');
                    break;
                case '[':
                    charStack.push(']');
                    break;
                default:
                    if(charStack.isEmpty() || charStack.pop() != ch) {
                        return false;
                    }
            }
        }

        return charStack.isEmpty();
    }

    public static void main(String a[]) {
        System.out.printf("\nString: %s - isValid: %b" , "{[()]}", new ValidParenthesis().isValid("{[()]}"));
        System.out.printf("\nString: %s - isValid: %b" , "{{[(]}", new ValidParenthesis().isValid("{{[(]}"));
        System.out.printf("\nString: %s - isValid: %b" , "{[{]}}", new ValidParenthesis().isValid("{[{]}}"));
    }
}
