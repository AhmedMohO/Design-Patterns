public class Director extends BorrowingApprover {
    @Override
    public void approveRequest(BorrowingRequest request) {
        System.out.println("Director approved borrowing request for " + request.getDays() + " days.");
        request.getBook().borrowBook(request.getUser());
    }
}
