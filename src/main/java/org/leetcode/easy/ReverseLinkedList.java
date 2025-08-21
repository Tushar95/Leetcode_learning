package org.leetcode.easy;

class ListNode {
    int value;
    ListNode nextNode;

    ListNode() {

    }

    ListNode(int value) {
        this.value = value;
        this.nextNode = null;
    }
}

public class ReverseLinkedList {

    public ListNode reversedListNode(ListNode head) {
        int count = 0;
        ListNode reversedNodeHead = head;
        while(head != null) {
            ListNode createNode = new ListNode(head.value);
            if(count != 0) {
                createNode.nextNode = reversedNodeHead;
            }
            reversedNodeHead = createNode;
            head = head.nextNode;
            count++;
        }
        return reversedNodeHead;
    }

    public ListNode createLinkedListNodes(int[] input) {
        ListNode newNode = new ListNode(input[0]);
        ListNode headNode = newNode;
        int count = 1;
        while(count < input.length) {
            newNode.nextNode = new ListNode(input[count]);
            newNode = newNode.nextNode;
            count++;
        }
        return headNode;
    }

    public void traverseListNode(ListNode head) {
        while(head != null) {
            System.out.printf("%d -> " , head.value);
            head = head.nextNode;
        }
    }

    public static void main(String a[]) {
        ListNode nodeToUse = new ReverseLinkedList().createLinkedListNodes(new int[] {1,2,3,4,5});
        System.out.printf("Creating and traversing plain list node: ");
        new ReverseLinkedList().traverseListNode(nodeToUse);
        System.out.printf("\nTraversing reversed list node: ");
        new ReverseLinkedList().traverseListNode(new ReverseLinkedList().reversedListNode(nodeToUse));
    }

}
