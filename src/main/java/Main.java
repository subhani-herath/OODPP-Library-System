// SRP: Main only starts the program and calls the services
public class Main {

    public static void main(String[] args) {
        System.out.println("LIBRARY SYSTEM");

        // DIP: Main is the only place that chooses the real (low-level) classes
        Repository database = new MySqlRepository();
        NotificationService notifier = new NotificationService(new EmailSender(), new SmsSender());

        BookService bookService = new BookService(database);
        MemberService memberService = new MemberService(database, notifier);
        LoanService loanService = new LoanService(database, notifier);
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
        BorrowingMember teacher = new BorrowingMember("Kamal", new TeacherPolicy(), "teacher@uwu.ac.lk", "0711111111");
        BorrowingMember student = new BorrowingMember("Nimal", new StudentPolicy(), "nimal@std.uwu.ac.lk", "0771234567");
        Member visitor = new Visitor("Saman", "visitor@gmail.com");
        memberService.registerMember(teacher);
        memberService.registerMember(student);
        memberService.registerMember(visitor);
        memberService.getMembers();

        // loans
        loanService.borrowBook(student, cleanCode);
        loanService.borrowBook(teacher, patterns);
        visitor.browse(refactoring.getTitle());   // visitors browse, they do not borrow
        loanService.extendLoan(student, cleanCode);
        loanService.returnBook(student, cleanCode, 5);
        loanService.returnBook(teacher, patterns, 2);
        loanService.showAllLoans();

        // notifications
        notifier.sendOverdueNotice(student);
        notifier.sendSMS(student.getPhone(), "Your book is due tomorrow");

        reportService.printReport(bookService, loanService);
        database.backup();

        // LSP: every kind of Member works the same way, no errors
        Member[] everyone = { teacher, student, visitor };
        for (Member m : everyone) {
            m.browse("Clean Code");
        }
        teacher.borrow("Clean Code");

        // ISP: each client only depends on the methods it uses
        BookSearch kioskSearch = new Kiosk();
        kioskSearch.searchBook("Java");
        BookLending kioskLending = new Kiosk();
        kioskLending.borrowBook("Java");

        AdminOperations desk = new LibrarianDesk();
        desk.printReport();
        desk.backupDatabase();
    }
}
