// SRP: Main only starts the program and calls the services
public class Main {

    public static void main(String[] args) {
        System.out.println("LIBRARY SYSTEM");

        Database database = new Database();
        BookService bookService = new BookService();
        MemberService memberService = new MemberService();
        LoanService loanService = new LoanService();
        NotificationService notifier = new NotificationService();
        ReportService reportService = new ReportService();

        database.connect();

        // books
        Book cleanCode = new Book("Clean Code", "Robert Martin");
        Book patterns = new Book("Design Patterns", "Gang of Four");
        Book refactoring = new Book("Refactoring", "Martin Fowler");
        bookService.addBook(cleanCode);
        bookService.addBook(patterns);
        bookService.addBook(refactoring);
        bookService.showBookDetails(cleanCode);
        bookService.searchBook("Clean Code", "Robert Martin");

        // members
        Member teacher = new Member("Kamal", new TeacherPolicy(), "teacher@uwu.ac.lk", "0711111111");
        Member student = new Member("Nimal", new StudentPolicy(), "nimal@std.uwu.ac.lk", "0771234567");
        Member visitor = new Visitor("Saman", "visitor@gmail.com");
        memberService.registerMember(teacher);
        memberService.registerMember(student);
        memberService.registerMember(visitor);
        memberService.getMembers();

        // loans
        loanService.borrowBook(student, cleanCode);
        loanService.borrowBook(teacher, patterns);
        loanService.borrowBook(visitor, refactoring);
        loanService.extendLoan(student, cleanCode);
        loanService.returnBook(student, cleanCode, 5);
        loanService.returnBook(teacher, patterns, 2);
        loanService.showAllLoans();

        // notifications
        notifier.sendOverdueNotice(student);
        notifier.sendSMS(student.getPhone(), "Your book is due tomorrow");

        reportService.printReport(bookService, loanService);
        database.backup();

        // problems left for the next members
        teacher.borrow("Clean Code");
        try {
            visitor.borrow("Clean Code");          // LSP problem
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        LibraryOperations kiosk = new Kiosk();     // ISP problem
        kiosk.searchBook("Java");
        try {
            kiosk.deleteAllBooks();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
