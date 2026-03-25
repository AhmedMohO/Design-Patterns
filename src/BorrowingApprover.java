public abstract class BorrowingApprover {
    protected BorrowingApprover nextApprover;

    public void setNext(BorrowingApprover nextApprover) {
        this.nextApprover = nextApprover;
    }

    public abstract void approveRequest(BorrowingRequest request);
}
