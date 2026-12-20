import java.util.ArrayList;
import java.util.List;

// SRP: only handles borrowing, returning and fines
// still has if/else on member type (Udani's OCP part)
public class LoanService {
    private List<Loan> loans = new ArrayList<>();
    private double totalFines = 0;
    private Database database = new Database();                         // DIP problem kept
    private NotificationService notifier = new NotificationService();  // DIP problem kept

    public int getBorrowLimit(String type) {
        if (type.equals("TEACHER")) {
            return 5;
        } else if (type.equals("STUDENT")) {
            return 3;
        }
        return 0;
    }

    public int getLoanDays(String type) {
        if (type.equals("TEACHER")) {
            return 30;
        } else if (type.equals("STUDENT")) {
            return 14;
        }
        return 0;
    }

    public double calculateFine(String type, int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        if (type.equals("TEACHER")) {
            return daysLate * 5;
        } else if (type.equals("STUDENT")) {
            return daysLate * 10;
        } else if (type.equals("VISITOR")) {
            return daysLate * 20;
        }
        return 0;
    }

    public boolean canBorrow(Member member) {
        return countActiveLoans(member) < getBorrowLimit(member.getType());
    }

    public void borrowBook(Member member, Book book) {
        if (member.getType().equals("VISITOR")) {
            System.out.println("Visitor can not borrow " + book.getTitle());
            return;
        }
        if (!canBorrow(member)) {
            System.out.println("Borrow limit reached!");
            return;
        }
        int days = getLoanDays(member.getType());
        loans.add(new Loan(member, book, days));
        book.setAvailable(false);
        System.out.println(member.getType() + " borrowed " + book.getTitle() + " for " + days + " days");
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
        System.out.println(member.getType() + " returned " + book.getTitle());
        double fine = calculateFine(member.getType(), daysLate);
        if (fine > 0) {
            totalFines = totalFines + fine;
            System.out.println("Fine: Rs. " + fine);
            notifier.sendEmail(member.getEmail(), "You have a fine of Rs. " + fine);
        }
        database.save("UPDATE loans SET returned = 1 ...");
    }

    public void extendLoan(Member member, Book book) {
        if (member.getType().equals("TEACHER")) {
            System.out.println("Loan extended by 14 days for " + book.getTitle());
        } else if (member.getType().equals("STUDENT")) {
            System.out.println("Loan extended by 7 days for " + book.getTitle());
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
