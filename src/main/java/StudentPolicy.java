public class StudentPolicy implements MemberPolicy {
    public String getTypeName() { return "STUDENT"; }
    public int getBorrowLimit() { return 3; }
    public int getLoanDays() { return 14; }
    public double getFinePerDay() { return 10; }
    public int getExtensionDays() { return 7; }
    public String getOverdueMessage() { return "Your book is overdue! Return it now!"; }
    public boolean sendsOverdueSms() { return true; }
}
