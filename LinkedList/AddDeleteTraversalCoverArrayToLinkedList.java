package LinkedList;

import java.util.*;
class Node{
  int data ;
  Node next ;
  Node(int data){
    this.data = data ;
    next = null ;
  }
}

 class MainAddDeleteTraversalCoverArrayToLinkedList {

  // convert array to LL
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

  // traverse LL
  static void traverse(Node head){
    Node current = head ;
    
    while(current != null){
      System.out.print(current.data+" ");
      current = current.next ;
    }
  }

  // add node at Start
  static Node addNodeStart(Node start ,int n){
    Node nn = new Node(n);
    nn.next = start ;
    return nn ;
  }

  // add Node at End
  static Node addNodeEnd(Node end , int n){
    Node nn = new Node(n);
    Node current = end ;
      
      while(current.next != null){
        current = current.next ;
      }

    current.next = nn ;
    return end ;
  }
  // add node at specific position
  static Node addNodeSpecificPos(Node spec ,int numNode, int pos){
    Node nn = new Node(numNode);
      
      if(pos == 0 ) return null ;
      else if(pos == 1){  // edge case
        nn.next = spec ;
        return nn ;
      }
      else if(pos == 2){
        Node temp = spec.next ;
        spec.next = nn ;
        nn.next = temp ;
        return spec ;
      }
      else{

        Node current = spec ;
        int point = 1 ;
         
         while(point < (pos-1)){
         current = current.next ;
         
         point++ ;
         }
        Node temp = current.next ;
        current.next = nn ;
        nn.next = temp ;
        
      }
      return spec ;
  }
  
  // delete node at specific position
  static Node deleteNode(Node head, int del) {

    // Empty Linked List
    if (head == null) {
        return null;
    }

    // Delete first node
    if (head.data == del) {
        return head.next;
    }

    Node current = head;

    while (current.next != null && current.next.data != del) {
        current = current.next;
    }

    // Value not found
    if (current.next == null) {
        return head;
    }

    // Delete node
    current.next = current.next.next;

    return head;
}
    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      int n = scn.nextInt();
      int arr[] = new int[n];
      for(int i = 0 ; i < n ;i++){
        arr[i] = scn.nextInt();
      }

      Node head = convertArrayToLL(arr);
      Node start = addNodeStart(head , 10);
      head = start ;

      Node end = addNodeEnd(head,10);

      Node specific = addNodeSpecificPos(head , 11 , 4);
      head = specific ;

      Node deleted = deleteNode(head ,50);
      traverse(head);
    }
}
