package ro.uvt.info.designpatternslab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.uvt.info.designpatternslab.models.Book;
import ro.uvt.info.designpatternslab.persistance.BooksRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BooksService {

    private final BooksRepository booksRepository;

    @Autowired
    public BooksService(BooksRepository booksRepository) {
        this.booksRepository = booksRepository;
    }

    public List<Book> getAllBooks() {
        return booksRepository.findAll();
    }

    public Book getBookById(Long id) {
        // findById returneaza Optional, folosim orElse(null) daca nu gaseste
        return booksRepository.findById(id).orElse(null);
    }

    public Book createBook(Book book) {
        return booksRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Optional<Book> foundBook = booksRepository.findById(id);
        if (foundBook.isPresent()) {
            Book existing = foundBook.get();
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            return booksRepository.save(existing);
        }
        return null;
    }

    public void deleteBook(Long id) {
        booksRepository.deleteById(id);
    }
}