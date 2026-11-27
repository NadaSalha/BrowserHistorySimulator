/**
 * Manages the bookmarks using a regular array with a fixed capacity of 5.
 * The variable "count" tracks how many bookmarks are saved.
 */
public class BookmarkManager {
    private static final int CAPACITY = 5;

    private String[] bookmarks;
    private int count;

    public BookmarkManager() {
        bookmarks = new String[CAPACITY];
        count = 0;
    }

    public boolean isFull() {
        return count == CAPACITY;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean contains(String url) {
        for (int i = 0; i < count; i++) {
            if (bookmarks[i].equalsIgnoreCase(url)) {
                return true;
            }
        }
        return false;
    }

    // try to add a bookmark. prints a message for every case
    // duplicate is checked before full, so the message is more accurate
    public void addBookmark(String url) {
        if (contains(url)) {
            System.out.println("This page is already bookmarked.");
            return;
        }
        if (isFull()) {
            System.out.println("Bookmarks are full (maximum " + CAPACITY + "). Cannot add more.");
            return;
        }
        bookmarks[count] = url;
        count++;
        System.out.println("Bookmark added: " + url);
    }

    // print all bookmarks, numbered from 1
    public void display() {
        if (isEmpty()) {
            System.out.println("No bookmarks saved yet");
            return;
        }
        System.out.println("Bookmarks:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + bookmarks[i]);
        }
    }
}
