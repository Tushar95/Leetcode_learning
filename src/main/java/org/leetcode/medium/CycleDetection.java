package org.leetcode.medium;

class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
  }

public class CycleDetection {

    public ListNode detectCycle(ListNode head) {
        // Using Floyd Hare Algorithm
        ListNode firstNode = head;
        ListNode secondNode = head;

        if(head == null) {
            return null;
        }else if(head.next == null) {
            return null;
        }

        while(true) {
            firstNode = firstNode.next;
            secondNode = secondNode.next;

            System.out.printf("\nFirstJump: - firstNode: %d, secondNode: %d", firstNode.val, secondNode.val);
            if(secondNode == null || secondNode.next == null) {
                return null;
            }else {
                secondNode = secondNode.next;
            }
            System.out.printf("\nSecondJump: - secondNode: %d", secondNode.val);
            if(firstNode == secondNode) {
                System.out.printf("\nCycle found at: firstNode: %d, secondNode: %d", firstNode.val, secondNode.val);
                break;
            }
        }

        // step 2: detect cycle position
        firstNode = head;
        int pos = 0;
        while(firstNode.val != secondNode.val) {
            firstNode = firstNode.next;
            secondNode = secondNode.next;
            pos++;
        }
        System.out.printf("\nCycle found at: %d with value: %d", pos, firstNode.val);
        return firstNode;
    }

    public ListNode createCyclicNode() {
        ListNode newNode = new ListNode(3);
        ListNode nextNode = new ListNode(2);
        ListNode nextNode1 = new ListNode(0);
        ListNode nextNode2 = new ListNode(-4);
        // link it
        newNode.next = nextNode;
        nextNode.next = nextNode1;
        nextNode1.next = nextNode2;
        nextNode2.next = nextNode;

        return newNode;
    }

    public static void main(String a[]) {
        new CycleDetection().detectCycle(new CycleDetection().createCyclicNode());
    }
}
