package org.leetcode.medium;

public class MNLinkedListReversal {
    class ListNode {
        int val;
        ListNode next;

        ListNode() {}
        ListNode(int value) {this.val = value;}
        ListNode(int value, ListNode nextNode) {this.val = value; this.next = nextNode;}
    }

    private void traverseListNode(ListNode head) {
        while(head != null) {
            System.out.printf("%d --> " , head.val);
            head = head.next;
        }
    }

    private ListNode createListNode(int[] input) {
        ListNode newNode = new ListNode(input[0]);
        ListNode headNode = newNode;
        int count = 1;
        while(count < input.length) {
            newNode.next = new ListNode(input[count]);
            newNode = newNode.next;
            count++;
        }
        return headNode;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left == right) {
            return head;
        }
        int headCount = 1;
        ListNode initialNode = new ListNode();
        ListNode tempNode = head;
        ListNode previousNode = new ListNode();
        ListNode initialInnerNode = new ListNode();
        while(left <= right && tempNode != null) {
            if(left == 1 && headCount == 1) {
                initialInnerNode = new ListNode(tempNode.val);
                previousNode = initialInnerNode;
            }else if(headCount+1 == left) {
                initialNode = tempNode;
                initialInnerNode = new ListNode(tempNode.next.val);
                previousNode = initialInnerNode;
            }else if(headCount > left && headCount <= right) {
                ListNode createNode = new ListNode(tempNode.val);
                createNode.next = previousNode;
                if(headCount == right && left != 1) {
                    initialNode.next = createNode;
                    initialInnerNode.next = tempNode.next;
                }else if(headCount == right){
                    initialInnerNode.next = tempNode.next;
                    return createNode;
                }
                previousNode = createNode;
            }
            headCount++;
            tempNode = tempNode.next;
        }
        return head;
    }

    public static void main(String a[]) {
        ListNode createNode = new MNLinkedListReversal().createListNode(new int[]{5,3});
        new MNLinkedListReversal().traverseListNode(createNode);
        System.out.println();
        new MNLinkedListReversal().traverseListNode(new MNLinkedListReversal().reverseBetween(createNode, 1, 2));
    }
}
