public class BookFactory {
    public static BookInterface createBook(String type, String title) {
        if (type == null) {
            return null;
        }
        if (type.equalsIgnoreCase("PHYSICAL")) {
            return new PhysicalBook(title);
        } else if (type.equalsIgnoreCase("EBOOK")) {
            return new EBookProxy(title);
        } else if (type.equalsIgnoreCase("HISTORICAL")) {
            return new HistoricalBook(title);
        }
        return new Book(title);
    }
}
