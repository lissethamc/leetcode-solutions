import java.util.HashMap;

public class Node {
    int val;
    Node next;
    Node random;

    public Node(int val){
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

class CopyListWithRandomPointer{
    public Node copyRandomList(Node head){
        HashMap<Node,Node> copies = new HashMap<>();
        Node current = head;
        while(current!=null){
            Node copiedNode = new Node(current.val);
            copies.put(current,copiedNode);
            current = current.next;
        }
        current = head;

        while(current!=null){
            Node copiedNodeAux = copies.get(current);

            copiedNodeAux.next = copies.get(current.next);
            copiedNodeAux.random = copies.get(current.random);
            current = current.next;
        }
        return copies.get(head);
    }

}