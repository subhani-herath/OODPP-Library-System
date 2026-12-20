// SRP: only prints reports
public class ReportService {

    public void printReport(BookService books, LoanService loans) {
        System.out.println("===== REPORT =====");
        System.out.println("Books: " + books.getTotalBooks());
        System.out.println("Loans: " + loans.getActiveLoanCount());
        System.out.println("Fines: Rs. " + loans.getTotalFines());
        System.out.println("==================");
    }
}
