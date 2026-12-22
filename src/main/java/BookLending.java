// ISP: small interface, only for borrowing and returning
public interface BookLending {
    void borrowBook(String title);
    void returnBook(String title);
}
