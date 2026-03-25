public class PremiumBookDecorator extends BookDecorator {
    public PremiumBookDecorator(BookInterface decoratedBook) {
        super(decoratedBook);
    }

    @Override
    public void borrowBook(User user) {
        super.borrowBook(user);
        System.out.println("Premium Access: Extra 10 days for borrowing are allowed.");
    }
}
