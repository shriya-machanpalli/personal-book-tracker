/**
 * The three shelves a book can be on.
 * I used an enum instead of plain strings so a typo like "finshed"
 * can't sneak into the list and break things later.
 */
public enum ReadingStatus {
    WANT_TO_READ("Want to Read"),
    CURRENTLY_READING("Currently Reading"),
    FINISHED("Finished");

    private final String label;

    ReadingStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}