public class Main {
    public static void main(String[] args) {
        LibraryFacade library = new LibraryFacade();
        LibraryService service = LibraryService.getInstance();

        User u1 = new User("John", false);
        User u2 = new User("Alice", true);
        service.addObserver(u1);
        service.addObserver(u2);

        BookInterface pBook = BookFactory.createBook("PHYSICAL", "Attack On Titan");
        BookInterface eBook = BookFactory.createBook("EBOOK", "Solo Leveling");
        BookInterface hBook = BookFactory.createBook("HISTORICAL", "History of Rome");
        
        BookInterface premiumBook = new PremiumBookDecorator(pBook);

        ExternalBook extBook = new ExternalBook("Clean Code", true, "Robert C. Martin", 2008);
        BookInterface adaptedBook = new ExternalBookAdapter(extBook);

        library.addBook(premiumBook);
        library.addBook(eBook); 
        library.addBook(hBook);
        library.addBook(adaptedBook);
        library.borrowBook(u1, "Attack On Titan", 5);
        library.borrowBook(u2, "Attack On Titan", 5);
        library.borrowBook(u1, "Solo Leveling", 5); 
        library.borrowBook(u2, "History of Rome", 10);
        library.borrowBook(u1, "Clean Code", 20); 
        library.returnBook("Attack On Titan");
    }
}
