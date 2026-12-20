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
    public ListNode middleNode(ListNode head) {
      int count=0;
      for(ListNode temp=head;temp!=null;temp=temp.next){
        count++;
      } 
      ListNode a=head;
      int []arr=new int[count];
      for(int i=0;i<count;i++){
        arr[i]=a.val;
        a=a.next;
      } 
      int x=count/2;
      ListNode b=head;
      for(int i=0;i<x;i++){
        b=b.next;
      }
      return b;
    }
}