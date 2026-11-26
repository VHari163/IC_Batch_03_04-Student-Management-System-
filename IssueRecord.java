
public class IssueRecord {

    private int memberId;
    private int bookId;
    private String bookName;
    private String memberName;
    private String status;

    IssueRecord(int memberId, int bookId,
                String bookName, String memberName) {

        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.memberName = memberName;
        this.status = "Active";
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    void displayRecord() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Issue Status: " + status);
        System.out.println("-----------------------------");
    }
}
