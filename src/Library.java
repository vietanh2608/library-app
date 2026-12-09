import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Library {
    private final Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(normalizeTitle(book.getTitle()), book);
    }

    public Book findBook(String title) {
        return books.get(normalizeTitle(title));
    }

    public Book removeBook(String title) {
        return books.remove(normalizeTitle(title));
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books.values());
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    private String normalizeTitle(String title) {
        return title.trim().toUpperCase(Locale.ROOT);
    }
}
