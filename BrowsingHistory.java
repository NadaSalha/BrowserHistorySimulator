/**
 * A singly linked list that stores the browsing history
 * in the order the websites were visited.
 * It keeps a head and a tail reference so adding at the end is fast.
 */
public class BrowsingHistory {
    private Node head;
    private Node tail;

    public BrowsingHistory() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // add a new URL at the end of the list
    public void add(String url) {
        Node newNode = new Node(url);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
    }

    // pprint all entries  from 1
    public void display() {
        if (isEmpty()) {
            System.out.println("Browsing history is empty.");
            return;
        }
        System.out.println("Browsing History:");
        Node current = head;
        int number = 1;
        while (current != null) {
            System.out.println(number + ". " + current.getUrl());
            current = current.getNext();
            number++;
        }
    }

    //  starts the recursive counting from the head
    public int countWebsites() {
        return countRecursive(head);
    }

    // counts the nodes starting from node
    private int countRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        
        return 1 + countRecursive(node.getNext());
    }
}
