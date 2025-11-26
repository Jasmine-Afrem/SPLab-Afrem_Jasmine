package ro.uvt.info.designpatternslab.services;

import org.springframework.stereotype.Service;
import ro.uvt.info.designpatternslab.models.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BooksService {
    // Simulăm o bază de date în memorie
    private Map<Long, Book> books = new HashMap<>();
    private long currentId = 1;

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(Long id) {
        return books.get(id);
    }

    public Book createBook(Book book) {
        book.setId(currentId++);
        books.put(book.getId(), book);
        return book;
    }

    public Book updateBook(Long id, Book book) {
        if (books.containsKey(id)) {
            book.setId(id);
            books.put(id, book);
            return book;
        }
        return null;
    }

    public void deleteBook(Long id) {
        books.remove(id);
    }
}