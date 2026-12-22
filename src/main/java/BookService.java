import java.util.ArrayList;
import java.util.List;

// SRP: only manages books
public class BookService {
    private List<Book> books = new ArrayList<>();
    private Repository database;

    // DIP: the repository is passed in, BookService does not know it is MySQL
    public BookService(Repository database) {
        this.database = database;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added: " + book.getTitle());
        database.save("INSERT INTO books ...");
    }

    public void removeBook(Book book) {
        books.remove(book);
        System.out.println("Book Removed: " + book.getTitle());
        database.save("DELETE FROM books ...");
    }

    public void updateBook(Book book) {
        System.out.println("Book Updated: " + book.getTitle());
        database.save("UPDATE books ...");
    }

    public Book searchBook(String title, String author) {
        System.out.println("Searched by title: " + title + ", author: " + author);
        for (Book b : books) {
            if (b.getTitle().equals(title) && b.getAuthor().equals(author)) {
                return b;
            }
        }
        return null;
    }

    public boolean isBookAvailable(Book book) {
        return book.isAvailable();
    }

    public void showBookDetails(Book book) {
        System.out.println(book.getTitle() + " by " + book.getAuthor()
                + (book.isAvailable() ? " (available)" : " (on loan)"));
    }

    public void printBookLabel() {
        System.out.println("=====================");
        System.out.println("  UWU LIBRARY BOOK   ");
        System.out.println("=====================");
    }

    public int getTotalBooks() { return books.size(); }
}
