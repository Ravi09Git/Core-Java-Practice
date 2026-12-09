package LinkedList;

import java.util.Scanner;
class Node{
    int data ;
    Node next ;
    Node(int data ){
        this.data = data ;
        this.next = null ;
    }
}
public class ReversedLinkedList {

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

    // traverse LinkedList
    static void Traverse(Node head){
        Node current = head ;
        while(current != null){
            System.out.print(current.data+" ");
            current = current.next ;
        }
    }

    //reverse LinkedList
    static Node reverseLL(Node head){
        Node current = head ;
        Node prev = null ;
        Node next = null ;
        
        while(current != null){
            next = current.next ;
            current.next = prev ;

            prev = current ;
            current = next ;
        }
        head = prev ;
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
        Traverse(head);
        System.out.println(); // new line
        Node rev = reverseLL(head);
        Traverse(rev);

    }
    
}
