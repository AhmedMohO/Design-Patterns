public class EBookProxy implements BookInterface {
    private EBook realEBook;
    private String title;

    public EBookProxy(String title) {
        this.title = title;
    }

    @Override
    public void borrowBook(User user) {
        if (user.isPremium()) {
            if (realEBook == null) {
                realEBook = new EBook(title);
            }
            realEBook.borrowBook(user);
        } else {
            System.out.println("Access Denied: '" + title + "' is an EBook and requires a premium account.");
        }
    }

    @Override
    public void returnBook() {
        if (realEBook != null) {
            realEBook.returnBook();
        } else {
            System.out.println("'" + title + "' has been returned.");
        }
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isAvailable() {
        if (realEBook != null) {
            return realEBook.isAvailable();
        }
        return true; 
    }
}
