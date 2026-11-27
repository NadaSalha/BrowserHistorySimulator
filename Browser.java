/**
 * The main logic of the browser.
 * It connects the Back Stack, the Forward Stack,
 * the browsing history and the bookmarks.
 */
public class Browser {
    private static final String HOME_PAGE = "www.google.com";

    private String currentPage;
    private WebsiteStack backStack;
    private WebsiteStack forwardStack;
    private BrowsingHistory history;
    private BookmarkManager bookmarkManager;

    public Browser() {
        currentPage = HOME_PAGE;
        backStack = new WebsiteStack();
        forwardStack = new WebsiteStack();
        history = new BrowsingHistory();
        bookmarkManager = new BookmarkManager();
        history.add(HOME_PAGE); 
    }

    public String getCurrentPage() {
        return currentPage;
    }

    // Ope1: visit a new website
    public void visitNewWebsite(String input) {

        String url = input.trim();

        if (url.isEmpty()) {
            System.out.println("Error: URL cannot be empty.");
            return;
        }
        if (url.matches(".*\\s.*")) {
            System.out.println("Error: URL cannot contain spaces.");
            return;
        }
        if (url.equalsIgnoreCase(currentPage)) {
            System.out.println("You are already on this page.");
            return;
        }

        backStack.push(currentPage);
        currentPage = url;
        history.add(url);
        clearForwardStack();
    }

    // clear the forward stack called when a new website is visited,
    // because the old "forward" pages are no longer in the path.
    private void clearForwardStack() {
        forwardStack.clear();
    }

    // Ope2: Go back
    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("No previous page to go back to.");
            return;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
    }

    // Ope3: Go forward
    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("No next page to go forward to.");
            return;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
    }

    // Ope4: Display history
    public void displayHistory() {
        history.display();
    }

    // Ope5: count visited websites byy using recursion
    public void countVisitedWebsites() {
        System.out.println("Total visited websites: " + history.countWebsites());
    }

    // Ope6: Add the current page to bookmarks
    public void addBookmark() {
        bookmarkManager.addBookmark(currentPage);
    }

    // Ope7: Display bookmarks
    public void displayBookmarks() {
        bookmarkManager.display();
    }

    public void showStacks() {
        System.out.println("Back Stack:    " + backStack);
        System.out.println("Forward Stack: " + forwardStack);
    }
}
