package LinkedList;

import java.util.*;
class Node{
  int data ;
  Node next ;
  Node(int data){
    this.data = data ;
    this.next = null ;
  }
}

public class findMiddleNode {
  // convert array to LinkedList
  static Node convertArrayToLL(int arr[]){
    Node head = new Node(arr[0]);
    Node current = head ;
    for(int i = 1 ; i < arr.length ;i++){
      Node nn = new Node(arr[i]);
      current.next = nn ;
      current = current.next ;
    }
    return head ;
  }
  // traversal LinkedList
  static void traversal(Node head){
    Node current = head ;
    while(current != null){
      System.out.print(current.data+" ");
      current = current.next ;
    }
  }

  // find middle Node
  static int findMiddleNode(Node head){
    Node current = head ;
    Node slow = head ;
    Node fast = head ;
    
    while(fast != null && fast.next != null){
      slow = slow.next ;
      fast = fast.next.next ;
    }
    return slow.data ;
  }

    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      int arr[] = {2,3,4,5,6,7,8};

      Node head = convertArrayToLL(arr);
      traversal(head);
      System.out.println();
      System.out.println("Middle Node: "+findMiddleNode(head));
    }
}
