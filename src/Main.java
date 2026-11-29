import java.util.ArrayList;
import java.util.Scanner;

/**
 * Personal Book Tracker: a text menu for managing a reading list.
 */
public class Main {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String DATA_FILE = "data/books.csv";

    public static void main(String[] args) {
        System.out.println("=== Personal Book Tracker ===");
        books = BookStorage.load(DATA_FILE);
        System.out.println("Loaded " + books.size() + " book(s).");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 0, 9);
            System.out.println();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    printBookList(books);
                    break;
                case 3:
                    removeBook();
                    break;
                case 4:
                    editBook();
                    break;
                case 5:
                    updateStatus();
                    break;
                case 6:
                    rateBook();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("That isn't an option.");
            }
            // Saving after every action (not just on exit) means nothing is
            // lost if the program is closed suddenly.
            BookStorage.save(DATA_FILE, books);
        }
        System.out.println("Goodbye, happy reading!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("----- Menu -----");
        System.out.println("1. Add a book");
        System.out.println("2. View all books");
        System.out.println("3. Remove a book");
        System.out.println("4. Edit a book's title or author");
        System.out.println("5. Update reading status");
        System.out.println("6. Rate a finished book");
        System.out.println("0. Exit");
    }

    private static void addBook() {
        String title = readText("Title: ");
        String author = readText("Author: ");
        // New books always start on the Want to Read shelf; the user can
        // change the status afterwards with "Update reading status".
        Book book = new Book(title, author, ReadingStatus.WANT_TO_READ, 0);
        books.add(book);
        System.out.println("Added: " + book);
    }

    private static void printBookList(ArrayList<Book> list) {
        if (list.isEmpty()) {
            System.out.println("No books to show.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Shows the list and returns the book the user picks, or null if they cancel.
     * Picking by number is easier than typing a long title exactly right.
     */
    private static Book chooseBook(String action) {
        if (books.isEmpty()) {
            System.out.println("Your list is empty. Add a book first.");
            return null;
        }
        printBookList(books);
        int number = readInt("Which book do you want to " + action + "? (0 to cancel): ", 0, books.size());
        if (number == 0) {
            return null;
        }
        // The list on screen starts at 1, but ArrayList positions start at 0.
        return books.get(number - 1);
    }

    private static void removeBook() {
        Book book = chooseBook("remove");
        if (book == null) {
            return;
        }
        books.remove(book);
        System.out.println("Removed \"" + book.getTitle() + "\".");
    }

    private static void editBook() {
        Book book = chooseBook("edit");
        if (book == null) {
            return;
        }
        System.out.println("Press Enter to keep the current value.");
        String title = readText("Title [" + book.getTitle() + "]: ");
        if (!title.isEmpty()) {
            book.setTitle(title);
        }
        String author = readText("Author [" + book.getAuthor() + "]: ");
        if (!author.isEmpty()) {
            book.setAuthor(author);
        }
        System.out.println("Updated: " + book);
    }

    private static ReadingStatus chooseStatus() {
        ReadingStatus[] options = ReadingStatus.values();
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i].getLabel());
        }
        int choice = readInt("New status: ", 1, options.length);
        return options[choice - 1];
    }

    private static void updateStatus() {
        Book book = chooseBook("update");
        if (book == null) {
            return;
        }
        book.setStatus(chooseStatus());
        System.out.println("Updated: " + book);
    }

    private static void rateBook() {
        Book book = chooseBook("rate");
        if (book == null) {
            return;
        }
        if (book.getStatus() != ReadingStatus.FINISHED) {
            System.out.println("You can only rate books you've finished. Mark it as Finished first.");
            return;
        }
        book.setRating(readInt("Rating (1-5): ", 1, 5));
        System.out.println("Rated: " + book);
    }
}