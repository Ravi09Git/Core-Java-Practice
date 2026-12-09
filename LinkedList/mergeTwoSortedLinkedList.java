package LinkedList;

import java.util.*;
class Node{
  int data ;
  Node next ;
  Node(int data){
    this.data= data ;
    this.next = null ;
  }
}
public class mergeTwoSortedLinkedList {
  // convert array to LinkedList
  static Node converArrayToLL(int arr[]){
    if(arr == null || arr.length == 0) {
    return null;
}
    Node head = new Node(arr[0]);
    Node current = head ;
    
    for(int i = 1 ; i < arr.length ;i++){
      Node nn = new Node(arr[i]);
      current.next = nn ;
      current = current.next ;
    }
    return head ;
  }

  // travese & print LL
  static void Traverse(Node head){
    Node current = head ;
    while(current != null){
      System.out.print(current.data+" ");
      current = current.next ;
    }
    System.out.println(); // new line
  }

  // Merge 2 sorted LinkedList
  static Node mergeTwoLL(Node list1 ,Node list2){
    Node l1 = list1 ;
    Node l2 = list2 ;
    Node dummy = new Node(1);
    Node d = dummy ;

    while(l1 != null && l2 != null){
      
      if(l1.data < l2.data){  // for list1
        d.next = l1 ;
        l1 = l1.next ;
        d = d.next ;
      }
      
      else{  //for list2
        d.next = l2 ;
        l2 = l2.next ;
        d = d.next ;
      }
    }
    // Remaining nodes
    if(l1 == null){
      d.next = l2 ;

    }
    else{
      d.next = l1 ;
    }
    return dummy.next ;
  }
  
    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      
      int arr1[] = {1,3,5,7,9};
      int arr2[] ={2,4,6,6,8,9};
      Node head1 = converArrayToLL(arr1);
      Node head2 = converArrayToLL(arr2);
      Node merge = mergeTwoLL(head1,head2);

      Traverse(merge);
          
  }
}
