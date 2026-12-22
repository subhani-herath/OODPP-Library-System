// OCP: each member type has its own rules.
// To add a new type (e.g. Staff), write a new class. No other class changes.
public interface MemberPolicy {
    String getTypeName();
    int getBorrowLimit();
    int getLoanDays();
    double getFinePerDay();
    int getExtensionDays();
    String getOverdueMessage();   // null = no overdue email
    boolean sendsOverdueSms();
}
