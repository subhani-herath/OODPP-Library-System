// SRP: Loan only holds loan data
public class Loan {
    private Member member;
    private Book book;
    private int loanDays;
    private boolean returned = false;

    public Loan(Member member, Book book, int loanDays) {
        this.member = member;
        this.book = book;
        this.loanDays = loanDays;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public int getLoanDays() { return loanDays; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
}
