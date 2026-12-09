package LinkedList;
class Node{
    int data ;
    Node next;
    Node(int data){
        this.data = data ;
        next = null ;
    }
}

public class TraversalLinkedList {
    static Node converArray(int arr[]){
        Node head = new Node(arr[0]);
        Node temp = head ;
        for(int i = 1 ; i < arr.length ;i++){
            Node nn = new Node(arr[i]);
            temp.next = nn ;
            temp = temp.next ;

            
        }
        return head ;
    }
    // // traversal linkedList
    static void traverse(Node head){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next ;
        }
        System.out.println();
    }
    // count 
    static int count(Node head){
        Node temp = head ;
        int count = 0 ;
        while(temp != null){
            count++ ;
            temp = temp.next ;
        }
        return count ;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        Node h = converArray(arr);
        traverse(h);// traverse calling
        int count = count(h);
        System.out.println("Count "+count);
       
        
        
    }
}
