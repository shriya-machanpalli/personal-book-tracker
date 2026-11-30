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
                case 7:
                    searchBooks();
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
        System.out.println("7. Search by title or author");
        System.out.println("0. Exit");
    }

    private static void addBook() {
        String title = readRequiredText("Title: ");
        String author = readRequiredText("Author: ");
        if (findBook(title, author) != null) {
            System.out.println("That book is already in your list.");
            return;
        }
        // New books always start on the Want to Read shelf; the user can
        // change the status afterwards with "Update reading status".
        Book book = new Book(title, author, ReadingStatus.WANT_TO_READ, 0);
        books.add(book);
        System.out.println("Added: " + book);
    }

    /** Ignores capital letters so "dune" and "Dune" count as the same book. */
    private static Book findBook(String title, String author) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                return book;
            }
        }
        return null;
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

    /**
     * Keeps asking until the user types a whole number between min and max.
     * I read the whole line and convert it myself instead of using
     * scanner.nextInt(), because nextInt() leaves the Enter key behind and
     * makes the next text prompt get skipped.
     */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\" isn't a number. Please try again.");
            }
        }
    }

    /**
     * Commas aren't allowed because the CSV file uses commas to separate
     * columns. Blocking them was simpler than adding quote handling to the file.
     */
    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.contains(",")) {
                return input;
            }
            System.out.println("Please don't use commas.");
        }
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            String input = readText(prompt);
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This can't be empty.");
        }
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

    /** Finds books whose title or author contains the search words, ignoring capitals. */
    private static void searchBooks() {
        String query = readRequiredText("Search for: ").toLowerCase();
        ArrayList<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query)
                    || book.getAuthor().toLowerCase().contains(query)) {
                results.add(book);
            }
        }
        System.out.println("Found " + results.size() + " book(s):");
        printBookList(results);
    }
}