package ro.uvt.info.designpatternslab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.uvt.info.designpatternslab.commands.*;
import ro.uvt.info.designpatternslab.models.Book;
import ro.uvt.info.designpatternslab.observer.AllBooksSubject;
import ro.uvt.info.designpatternslab.services.BooksService;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;
    private final AllBooksSubject allBooksSubject;

    @Autowired
    public BooksController(BooksService booksService, AllBooksSubject allBooksSubject) {
        this.booksService = booksService;
        this.allBooksSubject = allBooksSubject;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return new GetAllBooksCommand(booksService).execute();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return new GetBookByIdCommand(booksService, id).execute();
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        Command<Book> command = new CreateBookCommand(booksService, book);
        Book savedBook = command.execute();

        allBooksSubject.add(savedBook);

        return savedBook;
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return new UpdateBookCommand(booksService, id, book).execute();
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        new DeleteBookCommand(booksService, id).execute();
    }
}