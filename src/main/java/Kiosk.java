// ISP fixed: the kiosk only implements what it really does, so nothing throws
public class Kiosk implements BookSearch, BookLending {
    public void searchBook(String title) { System.out.println("Kiosk searching " + title); }
    public void borrowBook(String title) { System.out.println("Kiosk borrow " + title); }
    public void returnBook(String title) { System.out.println("Kiosk return " + title); }
}
