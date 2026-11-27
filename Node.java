/**
 * One node used by both the linked list (browsing history)
 * and the stacks (back and forward).
 * It stores one website URL and a reference to the next node.
 */
public class Node {
    private String url;
    private Node next;

    public Node(String url) {
        this.url = url;
        this.next = null;
    }

    public String getUrl() {
        return url;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
