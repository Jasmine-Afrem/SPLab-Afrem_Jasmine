package ro.uvt.info.designpatternslab.observer;

import org.springframework.stereotype.Component;
import ro.uvt.info.designpatternslab.models.Book;

import java.util.ArrayList;
import java.util.List;

@Component
public class AllBooksSubject {
    private final List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void add(Book book) {
        notifyObservers(book);
    }

    private void notifyObservers(Book book) {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(book);
        }
    }
}