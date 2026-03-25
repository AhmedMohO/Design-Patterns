public class Manager extends BorrowingApprover {
    @Override
    public void approveRequest(BorrowingRequest request) {
        if (request.getDays() <= 14) {
            System.out.println("Manager approved borrowing request for " + request.getDays() + " days.");
            request.getBook().borrowBook(request.getUser());
        } else if (nextApprover != null) {
            nextApprover.approveRequest(request);
        }
    }
}
