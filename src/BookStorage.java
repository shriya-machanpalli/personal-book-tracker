import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Saves the reading list to a CSV file and loads it back.
 * Each line looks like: title,author,status,rating
 */
public class BookStorage {
    private static final String HEADER = "title,author,status,rating";

    /**
     * A missing file isn't an error: it just means this is the first run,
     * so we start with an empty list. Lines that can't be read are skipped
     * so one bad line doesn't lose the whole list.
     */
    public static ArrayList<Book> load(String filePath) {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return books;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.equals(HEADER)) {
                    continue;
                }
                Book book = parseLine(line);
                if (book == null) {
                    System.out.println("Skipped a line I couldn't read: " + line);
                } else {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.out.println("Couldn't read " + filePath + ", starting with an empty list.");
        }
        return books;
    }

    public static void save(String filePath, ArrayList<Book> books) {
        // FileWriter replaces the whole file each time, which is what we want:
        // the list in memory is always the complete, up-to-date list.
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(HEADER + "\n");
            for (Book book : books) {
                writer.write(book.getTitle() + "," + book.getAuthor() + ","
                        + book.getStatus().name() + "," + book.getRating() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Couldn't save to " + filePath + ": " + e.getMessage());
        }
    }

    /** Returns null if the line isn't in the expected format. */
    private static Book parseLine(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            return null;
        }
        try {
            ReadingStatus status = ReadingStatus.valueOf(parts[2]);
            int rating = Integer.parseInt(parts[3]);
            return new Book(parts[0], parts[1], status, rating);
        } catch (IllegalArgumentException e) {
            // Thrown by valueOf for an unknown status, or by parseInt for a non-number.
            return null;
        }
    }
}