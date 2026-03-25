public class LibraryFacade {
    private LibraryService libraryService;
    private BorrowingApprover chain;

    public LibraryFacade() {
        this.libraryService = LibraryService.getInstance();
        
        Librarian librarian = new Librarian();
        Manager manager = new Manager();
        Director director = new Director();
        
        librarian.setNext(manager);
        manager.setNext(director);
        
        this.chain = librarian;
    }

    public void borrowBook(User user, String title, int days) {
        BookInterface book = libraryService.findBook(title);
        if (book != null) {
            if (book.isAvailable()) {
                BorrowingRequest request = new BorrowingRequest(days, user, book);
                chain.approveRequest(request);
            } else {
                System.out.println(title + " is not available.");
            }
        } else {
            System.out.println("Book not found.");
        }
    }

    public void returnBook(String title) {
        libraryService.returnBook(title);
    }

    public void addBook(BookInterface book) {
        libraryService.addBook(book);
    }
}
