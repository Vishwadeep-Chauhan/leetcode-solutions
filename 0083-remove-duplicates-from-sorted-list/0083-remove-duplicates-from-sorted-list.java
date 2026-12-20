class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        int count = 0;

        for(ListNode temp = head; temp != null; temp = temp.next) {
            count++;
        }

        int[] arr = new int[count];
        ListNode temp = head;

        for(int i = 0; i < count; i++) {
            arr[i] = temp.val;
            temp = temp.next;
        }

        ListNode newHead = null;
        ListNode tail = null;

        for(int i = 0; i < count; i++) {
            if(i == 0 || arr[i] != arr[i - 1]) {
                ListNode node = new ListNode(arr[i]);

                if(newHead == null) {
                    newHead = node;
                    tail = node;
                } else {
                    tail.next = node;
                    tail = node;
                }
            }
        }

        return newHead;
    }
}