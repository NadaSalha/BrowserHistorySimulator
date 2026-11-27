/**
 * A simple stack (LIFO) built with linked nodes.
 * The top of the stack is the head of the linked nodes,
 * so push and pop are done at the same end.
 */
public class WebsiteStack {
    private Node top;

    public WebsiteStack() {
        top = null;
    }

    public void push(String url) {
        Node newNode = new Node(url);
        newNode.setNext(top);
        top = newNode;
    }

    // remove the top URL and return it 
    public String pop() {
        // returns null if the stack is empty.
        if (isEmpty()) {
            return null;
        }
        String url = top.getUrl();
        top = top.getNext();
        return url;
    }

    // return the top URL without removing it. 
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.getUrl();
    }

    public boolean isEmpty() {
        return top == null;
    }

    // remove all items from the stack
    public void clear() {
        top = null;
    }

    // text form of the stack , from top to bottom 
    public String toString() {
        if (isEmpty()) {
            return "[empty]";
        }
        String result = "";
        Node current = top;
        while (current != null) {
            result = result + current.getUrl();
            if (current.getNext() != null) {
                result = result + " -> ";
            }
            current = current.getNext();
        }
        return "top: " + result;
    }
}
