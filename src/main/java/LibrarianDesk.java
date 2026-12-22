// ISP: the librarian's desk is a client that really needs all three interfaces
public class LibrarianDesk implements BookSearch, BookLending, AdminOperations {
    public void searchBook(String title) { System.out.println("Desk searching " + title); }
    public void borrowBook(String title) { System.out.println("Desk borrow " + title); }
    public void returnBook(String title) { System.out.println("Desk return " + title); }
    public void addBook() { System.out.println("Desk added a book"); }
    public void removeBook() { System.out.println("Desk removed a book"); }
    public void deleteAllBooks() { System.out.println("Desk deleted all books"); }
    public void calculateFine() { System.out.println("Desk calculating fine"); }
    public void sendNotification() { System.out.println("Desk sending notification"); }
    public void printReport() { System.out.println("Desk printing report"); }
    public void backupDatabase() { System.out.println("Desk backing up database"); }
}
