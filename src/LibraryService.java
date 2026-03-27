import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private static final LibraryService instance = new LibraryService();
    private final List<BookInterface> books = new ArrayList<>();

    private LibraryService() {

    }

    public static LibraryService getInstance() {
        return instance;
    }

    public String addBook(BookInterface book) {
        if (book == null || normalizeTitle(book.getTitle()) == null) {
            return "Invalid book.";
        }
        if (findBook(book.getTitle()) != null) {
            return "Book already exists.";
        }
        books.add(book);
        return "Book added: " + book.getTitle();
    }

    public BookInterface findBook(String title) {
        String normalizedTitle = normalizeTitle(title);
        if (normalizedTitle == null) {
            return null;
        }

        for (BookInterface book : books) {
            if (book.getTitle().equalsIgnoreCase(normalizedTitle)) {
                return book;
            }
        }
        return null;
    }

    public String borrowBook(String title, User user) {
        if (user == null) {
            return "User is invalid.";
        }
        BookInterface book = findBook(title);
        if (book == null) {
            return "Book not found.";
        }
        if (book.borrowBook(user)) {
            return user.getName() + " borrowed: " + book.getTitle();
        }
        return "Cannot borrow: " + book.getTitle();
    }

    public String returnBook(String title) {
        BookInterface book = findBook(title);
        if (book == null) {
            return "Book not found.";
        }
        if (book.returnBook()) {
            return "Returned: " + book.getTitle();
        }
        return "Cannot return: " + book.getTitle();
    }

    public String removeBook(String title) {
        BookInterface book = findBook(title);
        if (book == null) {
            return "Book not found.";
        }
        if (!book.isAvailable()) {
            return "Cannot remove borrowed book.";
        }
        books.remove(book);
        return "Removed: " + book.getTitle();
    }

    public String listBooks() {
        if (books.isEmpty()) {
            return "No books in library.";
        }

        StringBuilder text = new StringBuilder();
        for (BookInterface book : books) {
            text.append(book.getTitle());
            text.append(" - ");
            if (book.isAvailable()) {
                text.append("Available");
            } else {
                text.append("Borrowed");
            }
            text.append("\n");
        }
        return text.toString();
    }

    private String normalizeTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }
        return title.trim();
    }
}
