package LinkedList;
class Node{
    int data ;
    Node next ;
    Node(int data){
        this.data = data ;
        next = null ;
    }
}
public class CreateArrayList {
    public static void main(String[] args) {
        Node n = new Node(10);
        System.out.println(n.data);
    }
}
