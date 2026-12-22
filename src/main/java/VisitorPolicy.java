public class VisitorPolicy implements MemberPolicy {
    public String getTypeName() { return "VISITOR"; }
    public int getBorrowLimit() { return 0; }
    public int getLoanDays() { return 0; }
    public double getFinePerDay() { return 20; }
    public int getExtensionDays() { return 0; }
    public String getOverdueMessage() { return null; }
    public boolean sendsOverdueSms() { return false; }
}
