import java.util.Scanner;

/**
 * Console menu for the Browser Simulator.
 * This class only reads input and shows the menu.
 * The browser logic is inside the Browser class.
 */
public class BrowserSimulator {
    private Scanner scanner;
    private Browser browser;

    public BrowserSimulator() {
        scanner = new Scanner(System.in);
        browser = new Browser();
    }

    private void showMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("         BROWSER SIMULATOR");
        System.out.println("====================================");
        System.out.println("Current Page: " + browser.getCurrentPage());
        System.out.println("1. Visit a New Website");
        System.out.println("2. Go Back");
        System.out.println("3. Go Forward");
        System.out.println("4. Display Browsing History");
        System.out.println("5. Count Visited Websites");
        System.out.println("6. Add Bookmark");
        System.out.println("7. Display Bookmarks");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    //returns -1 if the input is not a valid number.
    private int readChoice() {
        // if there is no more input //for example ctrl+D// exit safely
        if (!scanner.hasNextLine()) {
            return 8;
        }
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("Error: You did not enter anything.");
            return -1;
        }
        try {
            int choice = Integer.parseInt(line);
            if (choice < 1 || choice > 8) {
                System.out.println("Error: Please choose a number from 1 to 8.");
                return -1;
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a number, not letters.");
            return -1;
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.print("Enter URL: ");
                String url = "";
                if (scanner.hasNextLine()) {
                    url = scanner.nextLine();
                }
                browser.visitNewWebsite(url);
                break;
            case 2:
                browser.goBack();
                break;
            case 3:
                browser.goForward();
                break;
            case 4:
                browser.displayHistory();
                break;
            case 5:
                browser.countVisitedWebsites();
                break;
            case 6:
                browser.addBookmark();
                break;
            case 7:
                browser.displayBookmarks();
                break;
            default:
                break;
        }
    }

    public void run() {
        int choice = -1;
        while (choice != 8) {
            showMenu();
            choice = readChoice();
            if (choice != -1 && choice != 8) {
                handleChoice(choice);
            }
        }
        System.out.println("Goodbye!");
    }

    public static void main(String[] args) {
        BrowserSimulator app = new BrowserSimulator();
        app.run();
    }
}
