package ro.uvt.info.designpatternslab.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.uvt.info.designpatternslab.commands.*;
import ro.uvt.info.designpatternslab.models.Book;
import ro.uvt.info.designpatternslab.services.BooksService;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;

    @Autowired
    public BooksController(BooksService booksService) {
        this.booksService = booksService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        Command<List<Book>> command = new GetAllBooksCommand(booksService);
        return command.execute();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        Command<Book> command = new GetBookByIdCommand(booksService, id);
        return command.execute();
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        Command<Book> command = new CreateBookCommand(booksService, book);
        return command.execute();
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        Command<Book> command = new UpdateBookCommand(booksService, id, book);
        return command.execute();
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        Command<Void> command = new DeleteBookCommand(booksService, id);
        command.execute();
    }
}