# Browser History Simulator

A Java console application that simulates basic browser navigation and bookmarks. It demonstrates linked lists, stacks, and recursive counting.

## Features

- Visit a website, with checks for empty URLs, spaces, and the current page.
- Navigate backward and forward through previously visited pages.
- View browsing history and count visits recursively.
- Bookmark the current page and display saved bookmarks (up to five).
- Display the back and forward stacks.

## Requirements

- Java Development Kit (JDK) installed and available on your `PATH`.

## Run

From the project directory, compile the Java files and start the simulator:

```powershell
javac *.java
java BrowserSimulator
```

Choose an option from the menu. Select **8** to exit.

## Data structures

- `WebsiteStack` uses linked nodes to implement the back and forward stacks.
- `BrowsingHistory` stores visited pages in a singly linked list and counts them recursively.
- `BookmarkManager` stores up to five bookmarks in a fixed-size array.
