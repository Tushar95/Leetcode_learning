package org.leetcode.medium;

import java.util.Stack;

class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
}

public class FlattenDoublyLinkedList {

    public Node flatten(Node head) {
        if (head == null) return null;
        Node currentNode = head;
        Node nextNode = null;

        while(currentNode != null) {
            if(currentNode.child != null) {
                nextNode = currentNode.next;
                currentNode.next = flatten(currentNode.child);
                currentNode.child = null;
                Node childHead = currentNode.next;
                childHead.prev = currentNode;
                while(childHead.next != null) {
                    childHead = childHead.next;
                }
                childHead.next = nextNode;

                if (nextNode != null) {
                    nextNode.prev = childHead;
                }
                currentNode = childHead;
            }
            currentNode = currentNode.next;
        }
        return head;
    }

    public void traverseFlattenedList(Node input) {
        Node prev = null;
        while(input != null) {
            System.out.printf("%d -> " , input.val);
            prev = input;
            input = input.next;
        }

        System.out.printf("\nIn reverse: ");
        //traversing in reverse
        while(prev != null) {
            System.out.printf("%d -> " , prev.val);
            prev = prev.prev;
        }
    }

    public Node createNodesFromListInput(Integer[] input) {
        Node previousNode = null;
        Node nextNode = null;
        Node childNode = null;
        int count = 0;
        Node headNode = null;
        for(int i = input.length-1; i >= 0; i--) {
            if(input[i] == null) {
                if(count == 0) {
                    childNode = previousNode;
                    previousNode = null;
                }
                count++;
            }else {
                if(count > 0) {
                    headNode = new Node();
                    headNode.val = input[i];
                    headNode.next = previousNode;
                    headNode.prev = null;
                    headNode.child = null;
                    if(previousNode != null) {
                        previousNode.prev = headNode;
                    }
                    previousNode = headNode;
                    count--;
                }else {
                    headNode = new Node();
                    headNode.val = input[i];
                    headNode.next = previousNode;
                    headNode.prev = null;
                    headNode.child = (childNode != null ? childNode : null);
                    childNode = null;
                    if(previousNode != null) {
                        previousNode.prev = headNode;
                    }
                    previousNode = headNode;
                }
            }
        }
        return headNode;
    }

    public static void main(String a[]) {
//        new FlattenDoublyLinkedList().createNodesFromListInput(new Integer[]{1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12});
//        new FlattenDoublyLinkedList().traverseFlattenedList(new FlattenDoublyLinkedList().createNodesFromListInput(new Integer[]{1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12}));
        System.out.println();
        new FlattenDoublyLinkedList().traverseFlattenedList(new FlattenDoublyLinkedList().flatten(new FlattenDoublyLinkedList().createNodesFromListInput(new Integer[]{1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12})));
    }

}
