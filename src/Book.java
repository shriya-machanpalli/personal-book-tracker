/**
 * One book in the reading list.
 */
public class Book {
    private String title;
    private String author;
    private ReadingStatus status;
    private int rating; // 0 means "not rated yet", otherwise 1-5

    public Book(String title, String author, ReadingStatus status, int rating) {
        this.title = title;
        this.author = author;
        this.status = status;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public ReadingStatus getStatus() {
        return status;
    }

    /**
     * Moving a book off the Finished shelf clears its rating, because
     * only finished books should have a rating.
     */
    public void setStatus(ReadingStatus status) {
        this.status = status;
        if (status != ReadingStatus.FINISHED) {
            rating = 0;
        }
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        String text = "\"" + title + "\" by " + author + " - " + status.getLabel();
        if (status == ReadingStatus.FINISHED) {
            text += rating == 0 ? " (not rated)" : " (" + rating + "/5)";
        }
        return text;
    }
}