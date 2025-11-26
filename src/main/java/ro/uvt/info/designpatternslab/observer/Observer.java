package ro.uvt.info.designpatternslab.observer;

import ro.uvt.info.designpatternslab.models.Book;

public interface Observer {
    void update(Book book);
}