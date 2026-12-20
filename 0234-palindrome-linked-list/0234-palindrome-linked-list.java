class Solution {
    public boolean isPalindrome(ListNode head) {
        int count = 0;
        ListNode temp = head;

        while(temp != null) {
            count++;
            temp = temp.next;
        }

        int[] arr = new int[count];
        temp = head;

        for(int i = 0; i < count; i++) {
            arr[i] = temp.val;
            temp = temp.next;
        }

        int l = 0, r = count - 1;

        while(l < r) {
            if(arr[l] != arr[r]) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
}