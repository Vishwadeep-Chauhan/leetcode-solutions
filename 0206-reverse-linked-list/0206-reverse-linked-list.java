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
    public ListNode reverseList(ListNode head) {
        int count=0;
     for(ListNode temp=head;temp!=null;temp=temp.next){
        count++;
     }  
     int[] arr=new int[count];
    ListNode a=head;
     for(int i=0;i<count;i++){
        arr[i]=a.val;
        a=a.next;
     }
    int l=0;
    int r=arr.length-1;
    while(l<r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        l++;
        r--;
    }
    ListNode b=head;
    for(int i=0;i<count;i++){
        b.val=arr[i];
        b=b.next;
    }
    return head;
    }
}