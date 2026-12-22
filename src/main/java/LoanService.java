import java.util.ArrayList;
import java.util.List;

// SRP: only handles borrowing, returning and fines
public class LoanService {
    private List<Loan> loans = new ArrayList<>();
    private double totalFines = 0;
    private Repository database;
    private NotificationService notifier;

    // DIP: dependencies are passed in through the constructor
    public LoanService(Repository database, NotificationService notifier) {
        this.database = database;
        this.notifier = notifier;
    }

    // OCP: rules come from the member's policy, so no if/else on type here
    public double calculateFine(Member member, int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        return daysLate * member.getPolicy().getFinePerDay();
    }

    public boolean canBorrow(Member member) {
        return countActiveLoans(member) < member.getPolicy().getBorrowLimit();
    }

    // LSP: only a BorrowingMember can be passed here, so a Visitor can not even reach this method
    public void borrowBook(BorrowingMember member, Book book) {
        MemberPolicy policy = member.getPolicy();
        if (policy.getBorrowLimit() == 0) {
            System.out.println(policy.getTypeName() + " can not borrow " + book.getTitle());
            return;
        }
        if (!canBorrow(member)) {
            System.out.println("Borrow limit reached!");
            return;
        }
        int days = policy.getLoanDays();
        loans.add(new Loan(member, book, days));
        book.setAvailable(false);
        System.out.println(policy.getTypeName() + " borrowed " + book.getTitle() + " for " + days + " days");
        database.save("INSERT INTO loans ...");
        notifier.sendEmail(member.getEmail(), "You borrowed " + book.getTitle());
    }

    public void returnBook(Member member, Book book, int daysLate) {
        Loan loan = findActiveLoan(member, book);
        if (loan == null) {
            System.out.println("No active loan found!");
            return;
        }
        loan.setReturned(true);
        book.setAvailable(true);
        System.out.println(member.getPolicy().getTypeName() + " returned " + book.getTitle());
        double fine = calculateFine(member, daysLate);
        if (fine > 0) {
            totalFines = totalFines + fine;
            System.out.println("Fine: Rs. " + fine);
            notifier.sendEmail(member.getEmail(), "You have a fine of Rs. " + fine);
        }
        database.save("UPDATE loans SET returned = 1 ...");
    }

    public void extendLoan(Member member, Book book) {
        int extra = member.getPolicy().getExtensionDays();
        if (extra > 0) {
            System.out.println("Loan extended by " + extra + " days for " + book.getTitle());
        } else {
            System.out.println("Can not extend!");
        }
    }

    public void showAllLoans() {
        System.out.println("Active Loans: " + getActiveLoanCount());
    }

    public int getActiveLoanCount() {
        int count = 0;
        for (Loan l : loans) {
            if (!l.isReturned()) count++;
        }
        return count;
    }

    public double getTotalFines() { return totalFines; }

    private int countActiveLoans(Member member) {
        int count = 0;
        for (Loan l : loans) {
            if (l.getMember() == member && !l.isReturned()) count++;
        }
        return count;
    }

    private Loan findActiveLoan(Member member, Book book) {
        for (Loan l : loans) {
            if (l.getMember() == member && l.getBook() == book && !l.isReturned()) return l;
        }
        return null;
    }
}
