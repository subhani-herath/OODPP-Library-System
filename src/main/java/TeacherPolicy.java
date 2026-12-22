public class TeacherPolicy implements MemberPolicy {
    public String getTypeName() { return "TEACHER"; }
    public int getBorrowLimit() { return 5; }
    public int getLoanDays() { return 30; }
    public double getFinePerDay() { return 5; }
    public int getExtensionDays() { return 14; }
    public String getOverdueMessage() { return "Dear Sir/Madam, your book is overdue"; }
    public boolean sendsOverdueSms() { return false; }
}
