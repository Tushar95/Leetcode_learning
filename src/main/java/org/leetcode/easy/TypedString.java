package org.leetcode.easy;

public class TypedString {

    public boolean backspaceCompare(String s, String t) {
        int firstPointer = s.length()-1;
        int secondPointer = t.length()-1;
        while(firstPointer >=0 || secondPointer >=0) {
             if( (firstPointer >= 0 && s.charAt(firstPointer) == '#') || (secondPointer >= 0 && t.charAt(secondPointer) == '#')) {
                 if(firstPointer >= 0 && s.charAt(firstPointer) == '#') {
                     int backCount = 2;
                     while(backCount > 0 && firstPointer >= 0) {
                         firstPointer--;
                         backCount--;
                         if(firstPointer >= 0 && s.charAt(firstPointer) == '#') {
                             backCount+=2;
                         }
                     }
                 }
                 if(secondPointer >= 0 && t.charAt(secondPointer) == '#') {
                     int backCount = 2;
                     while(backCount > 0 && secondPointer >= 0) {
                         secondPointer--;
                         backCount--;
                         if(secondPointer >= 0 && t.charAt(secondPointer) == '#') {
                             backCount+=2;
                         }
                     }
                 }
                 if((firstPointer < 0 && !(secondPointer < 0)) || (secondPointer < 0 && !(firstPointer < 0))) {
                     return false;
                 }
             }else {
                 if( (firstPointer >= 0 && secondPointer >= 0) && s.charAt(firstPointer) != t.charAt(secondPointer)) {
                     return false;
                 }else if((firstPointer < 0 && !(secondPointer < 0)) || (secondPointer < 0 && !(firstPointer < 0))) {
                     return false;
                 }else {
                     firstPointer--;
                     secondPointer--;
                 }
             }
        }
        return true;
    }

    public static void main(String args[]) {
        System.out.printf("Is equal: %s" , new TypedString().backspaceCompare("bbbextm", "bbb#extm"));
    }

}
