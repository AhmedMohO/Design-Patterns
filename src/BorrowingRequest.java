public class BorrowingRequest {
    private int days;
    private User user;
    private BookInterface book;

    public BorrowingRequest(int days, User user, BookInterface book) {
        this.days = days;
        this.user = user;
        this.book = book;
    }

    public int getDays() {
        return days;
    }

    public User getUser() {
        return user;
    }

    public BookInterface getBook() {
        return book;
    }
}
