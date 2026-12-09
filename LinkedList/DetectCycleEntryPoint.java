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
public class DetectCycleEntryPoint {

    // convert array to LinkedList
    static Node convertArray(int arr[]){
      if(arr.length == 0) {
        return null;
      }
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

    // make LL cycled
    static Node createCycle(Node head){
      if(head == null || head.next == null || head.next.next == null){
        return head;
    }
      Node current = head ;
      Node target = head.next.next ;
      
      while(current.next != null){
        current =  current.next ;
        
      }
      current.next = target ;
      return head ;
    }

    // check is LL cycled
    static boolean isCycled(Node head){
      
      Node slow = head ;
      Node fast = head ;
      while(fast != null && fast.next != null){
        slow = slow.next ;
        fast = fast.next.next ;
        if( slow == fast){
          return true ;
        }
      }
      return false ;
    }

    // check entry point of cycle
    static Node entryPoint(Node head){
      Node slow = head ;
      Node fast = head ;
      
      while(fast != null && fast.next != null){
        slow = slow.next ;
        fast = fast.next.next ;
        
        if( slow == fast){
          slow = head ; // again slow srart from first
          
          // slow speed of fast
          while(slow != fast){
            slow = slow.next ;
            fast = fast.next;
            
          }
          return slow ;
        }
      }
      return null ;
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
        //Node rev = reverseLL(head);
        //Traverse(rev);

        //Node cycle = createCycle(head); 

        boolean checkCycle = isCycled(createCycle(head));
        if(checkCycle)System.out.println("LL is Cycled");
        else System.out.println("LL is Not Cycle");

        Node entry = entryPoint(head);
        //Node entry = entryPoint(head);

        if (entry != null) {
          System.out.println("Entry point: " + entry.data);
        } else {
            System.out.println("No cycle found");
        }

    }
    
}

