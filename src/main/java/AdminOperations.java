// ISP: staff-only operations, kept apart from what a kiosk needs
public interface AdminOperations {
    void addBook();
    void removeBook();
    void deleteAllBooks();
    void calculateFine();
    void sendNotification();
    void printReport();
    void backupDatabase();
}
