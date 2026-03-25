public class ExternalBookAdapter implements BookInterface {
    private ExternalBook externalBook;

    public ExternalBookAdapter(ExternalBook externalBook) {
        this.externalBook = externalBook;
    }

    @Override
    public void borrowBook(User user) {
        if (externalBook.isBorrowable()) {
            externalBook.setBorrowable(false);
            System.out.println(user.getName() + " borrowed external book: " + externalBook.getBookTitle());
        } else {
            System.out.println(externalBook.getBookTitle() + " is not available.");
        }
    }

    @Override
    public void returnBook() {
        externalBook.setBorrowable(true);
        System.out.println(externalBook.getBookTitle() + " has been returned.");
    }

    @Override
    public String getTitle() {
        return externalBook.getBookTitle();
    }

    @Override
    public boolean isAvailable() {
        return externalBook.isBorrowable();
    }
}
