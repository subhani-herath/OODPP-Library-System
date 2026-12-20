public class Kiosk implements LibraryOperations {
    public void addBook() { throw new UnsupportedOperationException("Kiosk can not add books"); }
    public void removeBook() { throw new UnsupportedOperationException("Kiosk can not remove books"); }
    public void searchBook(String title) { System.out.println("Kiosk searching " + title); }
    public void borrowBook(String title) { System.out.println("Kiosk borrow " + title); }
    public void returnBook(String title) { System.out.println("Kiosk return " + title); }
    public void calculateFine() { }
    public void sendNotification() { }
    public void printReport() { throw new UnsupportedOperationException("Kiosk can not print reports"); }
    public void backupDatabase() { throw new UnsupportedOperationException("Kiosk can not backup"); }
    public void deleteAllBooks() { throw new UnsupportedOperationException("Kiosk can not delete books"); }
}

