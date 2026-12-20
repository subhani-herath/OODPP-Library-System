public class Main {

    // global stuff
    static String dbUrl = "jdbc:mysql://localhost:3306/library";
    static String dbUser = "root";
    static String dbPassword = "1234";
    static String smtpServer = "smtp.gmail.com";
    static int totalBooks = 0;
    static int totalLoans = 0;
    static double totalFines = 0;

    public static void main(String[] args) {
        System.out.println("LIBRARY SYSTEM");
        connectToDatabase();
        addBook();
        removeBook();
        showBookDetails();
        isBookAvailable();
        searchBook("Clean Code", "Robert Martin");

        getMembers();
        registerTeacher();
        registerStudent();
        registerVisitor();
        setBorrowLimitTeacher();
        setBorrowLimitStudent();
        setBorrowLimitVisitor();
        canTeacherBorrow();
        canStudentBorrow();
        canVisitorBorrow();

        borrowBook("STUDENT", "Clean Code");
        borrowBook("TEACHER", "Design Patterns");
        borrowBook("VISITOR", "Refactoring");
        returnBook("STUDENT", "Clean Code", 5);
        returnBook("TEACHER", "Design Patterns", 2);
        extendLoan("STUDENT", "Clean Code");
        showAllLoans();

        sendWelcomeEmail("nimal@std.uwu.ac.lk");
        sendOverdueNotice("STUDENT", "nimal@std.uwu.ac.lk", "0771234567");
        sendSMS("0771234567", "Your book is due tomorrow");

        printReport();
        backupDatabase();

        // the "OOP" part
        Member m1 = new Member("Kamal");
        Member m2 = new Visitor("Saman");
        m1.borrow("Clean Code");
        try {
            m2.borrow("Clean Code");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        LibraryOperations kiosk = new Kiosk();
        kiosk.searchBook("Java");
        try {
            kiosk.deleteAllBooks();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // BOOKS
    public static void addBook() {
        System.out.println("Book Added!");
        totalBooks++;
        saveToDatabase("INSERT INTO books ...");
    }

    public static void removeBook() {
        System.out.println("Book Removed!");
        totalBooks--;
        saveToDatabase("DELETE FROM books ...");
    }

    public static void showBookDetails() {
        System.out.println("Show Book Details!");
    }

    public static void isBookAvailable() {
        System.out.println("Is Book Available!");
    }

    public static void searchBook(String title, String author) {
        System.out.println("Searched By" + title + "Author: " + author);
    }

    public static void updateBook() {
        System.out.println("Book Updated!");
        saveToDatabase("UPDATE books ...");
    }

    public static void printBookLabel() {
        System.out.println("=====================");
        System.out.println("  UWU LIBRARY BOOK   ");
        System.out.println("=====================");
    }

    // MEMBERS

    public static void getMembers() {
        System.out.println("Executing get memebers!");
    }

    public static void registerTeacher() {
        System.out.println("Register Teacher");
        saveToDatabase("INSERT INTO members (type) VALUES ('TEACHER')");
        sendWelcomeEmail("teacher@uwu.ac.lk");
    }

    public static void registerStudent() {
        System.out.println("Register Student");
        saveToDatabase("INSERT INTO members (type) VALUES ('STUDENT')");
        sendWelcomeEmail("student@std.uwu.ac.lk");
    }

    public static void registerVisitor() {
        System.out.println("Register Visitor");
        saveToDatabase("INSERT INTO members (type) VALUES ('VISITOR')");
        sendWelcomeEmail("visitor@gmail.com");
    }

    public static void setBorrowLimitTeacher() {
        System.out.println("Set Borrow Limit for Teacher");
    }

    public static void setBorrowLimitStudent() {
        System.out.println("Set Borrow Limit for Student");
    }

    public static void setBorrowLimitVisitor() {
        System.out.println("Set Borrow Limit for Visitor");
    }

    public static void canTeacherBorrow() {
        System.out.println("Check Borrow Status of Teacher");
    }

    public static void canStudentBorrow() {
        System.out.println("Check Borrow Status of Student");
    }

    // visitor can browse can not borrow
    public static void canVisitorBorrow() {
        System.out.println("Visitor can not borrow!!");
    }

    public static int getBorrowLimit(String type) {
        if (type.equals("TEACHER")) {
            return 5;
        } else if (type.equals("STUDENT")) {
            return 3;
        } else if (type.equals("VISITOR")) {
            return 0;
        }
        return 0;
    }

    public static int getLoanDays(String type) {
        if (type.equals("TEACHER")) {
            return 30;
        } else if (type.equals("STUDENT")) {
            return 14;
        }
        return 0;
    }

    // LOANS

    public static void borrowBook(String memberType, String title) {
        if (memberType.equals("VISITOR")) {
            System.out.println("Visitor can not borrow " + title);
            return;
        }
        if (totalLoans >= getBorrowLimit(memberType)) {
            System.out.println("Borrow limit reached!");
            return;
        }
        totalLoans++;
        System.out.println(memberType + " borrowed " + title + " for " + getLoanDays(memberType) + " days");
        saveToDatabase("INSERT INTO loans ...");
        sendEmail("member@uwu.ac.lk", "You borrowed " + title);
    }

    public static void returnBook(String memberType, String title, int daysLate) {
        totalLoans--;
        System.out.println(memberType + " returned " + title);
        double fine = calculateFine(memberType, daysLate);
        if (fine > 0) {
            totalFines = totalFines + fine;
            System.out.println("Fine: Rs. " + fine);
            sendEmail("member@uwu.ac.lk", "You have a fine of Rs. " + fine);
        }
        saveToDatabase("UPDATE loans SET returned = 1 ...");
    }

    public static double calculateFine(String memberType, int daysLate) {
        if (daysLate <= 0) {
            return 0;
        }
        if (memberType.equals("TEACHER")) {
            return daysLate * 5;
        } else if (memberType.equals("STUDENT")) {
            return daysLate * 10;
        } else if (memberType.equals("VISITOR")) {
            return daysLate * 20; // visitors can't borrow anyway??
        }
        return 0;
    }

    public static void extendLoan(String memberType, String title) {
        if (memberType.equals("TEACHER")) {
            System.out.println("Loan extended by 14 days for " + title);
        } else if (memberType.equals("STUDENT")) {
            System.out.println("Loan extended by 7 days for " + title);
        } else {
            System.out.println("Can not extend!");
        }
    }

    public static void isOverdue() {
        System.out.println("Checking Overdue!");
    }

    public static void showAllLoans() {
        System.out.println("Total Loans: " + totalLoans);
    }

    // NOTIFICATIONS

    public static void sendEmail(String to, String message) {
        System.out.println("Connecting to " + smtpServer + "...");
        System.out.println("EMAIL to " + to + ": " + message);
    }

    public static void sendSMS(String phone, String message) {
        System.out.println("Connecting to Dialog SMS Gateway...");
        System.out.println("SMS to " + phone + ": " + message);
    }

    public static void sendWelcomeEmail(String to) {
        sendEmail(to, "Welcome to UWU Library!");
    }

    public static void sendOverdueNotice(String memberType, String email, String phone) {
        if (memberType.equals("TEACHER")) {
            sendEmail(email, "Dear Sir/Madam, your book is overdue");
        } else if (memberType.equals("STUDENT")) {
            sendEmail(email, "Your book is overdue! Return it now!");
            sendSMS(phone, "Your book is overdue!");
        }
    }

    // DATABASE + REPORTS

    public static void connectToDatabase() {
        System.out.println("Connecting to " + dbUrl + " as " + dbUser + " / " + dbPassword);
    }

    public static void saveToDatabase(String sql) {
        System.out.println("[MySQL] " + sql);
    }

    public static void backupDatabase() {
        System.out.println("Backing up " + dbUrl + " ...");
    }

    public static void printReport() {
        System.out.println("===== REPORT =====");
        System.out.println("Books: " + totalBooks);
        System.out.println("Loans: " + totalLoans);
        System.out.println("Fines: Rs. " + totalFines);
        System.out.println("==================");
    }
}

// added later
class Member {
    String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(String title) {
        System.out.println(name + " borrowed " + title);
        Main.saveToDatabase("INSERT INTO loans ...");
    }
}

class Visitor extends Member {

    Visitor(String name) {
        super(name);
    }

    @Override
    void borrow(String title) {
        throw new UnsupportedOperationException("Visitors can not borrow books!");
    }
}

interface LibraryOperations {
    void addBook();

    void removeBook();

    void searchBook(String title);

    void borrowBook(String title);

    void returnBook(String title);

    void calculateFine();

    void sendNotification();

    void printReport();

    void backupDatabase();

    void deleteAllBooks();
}

class Kiosk implements LibraryOperations {
    public void addBook() {
        throw new UnsupportedOperationException("Kiosk can not add books");
    }

    public void removeBook() {
        throw new UnsupportedOperationException("Kiosk can not remove books");
    }

    public void searchBook(String title) {
        System.out.println("Kiosk searching " + title);
    }

    public void borrowBook(String title) {
        System.out.println("Kiosk borrow " + title);
    }

    public void returnBook(String title) {
        System.out.println("Kiosk return " + title);
    }

    public void calculateFine() {
    }

    public void sendNotification() {
    }

    public void printReport() {
        throw new UnsupportedOperationException("Kiosk can not print reports");
    }

    public void backupDatabase() {
        throw new UnsupportedOperationException("Kiosk can not backup");
    }

    public void deleteAllBooks() {
        throw new UnsupportedOperationException("Kiosk can not delete books");
    }
}