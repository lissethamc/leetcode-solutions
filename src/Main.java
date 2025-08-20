import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Node head = new Node(1);
        Node node2 = new Node(10);
        Node node3 = new Node(11);

        head.next = node2;
        node2.next = node3;

        head.random = null;
        node2.random = head;
        node3.random = node2;


        CopyListWithRandomPointer solution = new CopyListWithRandomPointer();
        Node copiedHead = solution.copyRandomList(head);

        printList(copiedHead);
    }
     private static void printList(Node head){
        Node current = head;
        while(current!=null){
            System.out.println(current.val);
            current = current.next;

        }

     }
}

