import java.util.ArrayList;
import java.util.Scanner;

/**
 * Personal Book Tracker: a text menu for managing a reading list.
 */
public class Main {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Personal Book Tracker ===");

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
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("That isn't an option.");
            }
        }
        System.out.println("Goodbye, happy reading!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("----- Menu -----");
        System.out.println("1. Add a book");
        System.out.println("2. View all books");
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
}