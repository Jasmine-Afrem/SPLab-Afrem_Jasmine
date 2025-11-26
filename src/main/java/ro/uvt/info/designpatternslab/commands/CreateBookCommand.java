package ro.uvt.info.designpatternslab.commands;

import ro.uvt.info.designpatternslab.models.Book;
import ro.uvt.info.designpatternslab.services.BooksService;

public class CreateBookCommand implements Command<Book> {
    private final BooksService booksService;
    private final Book bookToCreate;

    public CreateBookCommand(BooksService booksService, Book bookToCreate) {
        this.booksService = booksService;
        this.bookToCreate = bookToCreate;
    }

    @Override
    public Book execute() {
        return booksService.createBook(bookToCreate);
    }
}