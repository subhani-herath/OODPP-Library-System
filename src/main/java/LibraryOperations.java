// still a fat interface (Theekshana's ISP part)
public interface LibraryOperations {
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

