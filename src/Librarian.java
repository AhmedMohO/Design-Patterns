public class Librarian extends BorrowingApprover {
    @Override
    public void approveRequest(BorrowingRequest request) {
        if (request.getDays() <= 7) {
            System.out.println("Librarian approved borrowing request for " + request.getDays() + " days.");
            request.getBook().borrowBook(request.getUser());
        } else if (nextApprover != null) {
            nextApprover.approveRequest(request);
        }
    }
}
