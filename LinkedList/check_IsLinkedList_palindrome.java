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

public class check_IsLinkedList_palindrome {
// convert array to LinkedList
    static Node convertArray(int arr[]){
      if(arr.length == 0) return null ;
        Node head = new Node(arr[0]);
        Node current = head ;
        for(int i = 1 ; i < arr.length ;i++ ){
            Node nn = new Node(arr[i]);
            current.next = nn ;
            current = current.next ;
        }
        return head ;
    }
// traverse LinkedList
    static void Traverse(Node head){
        Node current = head ;
        while(current != null){
            System.out.print(current.data+" ");
            current = current.next ;
        }
    }

    //find middle Node
    static Node findMiddleNode(Node head){
      Node slow = head ;
      Node fast = head ;
      while(fast != null && fast.next != null){
        slow = slow.next ;
        fast = fast.next.next ;
      }
      return slow ;
    }

    // Reverse LinkedList
    static Node reverse(Node head){
    Node current = head ;
    Node prev = null ;

      while(current != null){
        
        Node next = current.next ;
        current.next = prev;
        prev = current ;
        current = next ;


      }
      head = prev ;
      return head ;
    }

    // check LinkedList is palindrome
    static boolean isPalindrome(Node head){
      if(head == null || head.next == null)return true ; // edge case
      Node slow = head ;
      Node fast = head ;
      Node mid = findMiddleNode(fast);
      Node revMid =reverse(mid);
      Node temp = revMid ;
      
      boolean isPali = true ;

      while(revMid != null ){
        if(slow.data != revMid.data) {
          isPali = false ;
          break ;
        }
        slow = slow.next ;
        revMid = revMid.next ;
      }
      
      reverse(temp); // again restore LinkedList as original LL
      
      
      return isPali ;
    }


    public static void main(String[] args) {
      int arr[] = {1,2,3,4};
      Node head = convertArray(arr);
      //Traverse(head);
      // Node mid = findMiddleNode(head);
      // System.out.println();
      // System.out.println("Mid data "+mid.data);
      boolean palindrome = isPalindrome(head);

      if(palindrome)System.out.println("LinkedList is palindrome");
      else{System.out.println("LinkedList is not palindrome");}
      //Traverse(head);
      

    }
}
