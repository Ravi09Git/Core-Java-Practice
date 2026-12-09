package LinkedList;

import java.util.*;
class Node{
    int data ;
    Node next ;
    Node(int data ){
        this.data = data ;
        this.next = null ;
    }
}
public class MiddleNode {
  // convert array to LinkedList
    static Node convertArray(int arr[]){
        Node head = new Node(arr[0]);
        Node current = head ;
        for(int i = 1 ; i < arr.length ;i++ ){
            Node nn = new Node(arr[i]);
            current.next = nn ;
            current = current.next ;
        }
        return head ;
    }
    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
        int len = scn.nextInt();
        int arr[] = new int[len];
        
        for(int i = 0 ; i < len ;i++){
            arr[i] = scn.nextInt();

        }
        Node head = convertArray(arr);

        Node slow = head ;
        Node fast = head ;
        while( fast != null && fast.next != null ){
          slow = slow.next ;
          fast = fast.next.next ;

        }
        System.out.println(slow.data+" : Middle Node");
        
    }
}
