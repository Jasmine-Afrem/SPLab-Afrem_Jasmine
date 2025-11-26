package ro.uvt.info.designpatternslab.commands;

import ro.uvt.info.designpatternslab.models.Book;
import ro.uvt.info.designpatternslab.services.BooksService;

public class UpdateBookCommand implements Command<Book> {
    private final BooksService booksService;
    private final Long id;
    private final Book bookToUpdate;

    public UpdateBookCommand(BooksService booksService, Long id, Book bookToUpdate) {
        this.booksService = booksService;
        this.id = id;
        this.bookToUpdate = bookToUpdate;
    }

    @Override
    public Book execute() {
        return booksService.updateBook(id, bookToUpdate);
    }
}