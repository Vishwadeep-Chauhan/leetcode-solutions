/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
       int count=0;
       for(ListNode temp1=list1;temp1!=null;temp1=temp1.next){
        count++;
       }
       for(ListNode temp2=list2;temp2!=null;temp2=temp2.next){
        count++;
       }
       int arr[]=new int[count];
        int i=0;
       for(ListNode a1=list1;a1!=null;a1=a1.next){
        arr[i++]=a1.val;
       }
       for(ListNode a2=list2;a2!=null;a2=a2.next){
        arr[i++]=a2.val;
       }
       Arrays.sort(arr);
       if(count == 0) {
    return null;
    }
       ListNode head = new ListNode(arr[0]);
        ListNode temp = head;

    for(int a = 1; a < count; a++) {
    temp.next = new ListNode(arr[a]);
    temp = temp.next;
    }   

    return head;
    }
}