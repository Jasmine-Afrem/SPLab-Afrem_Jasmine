package ro.uvt.info.designpatternslab.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.info.designpatternslab.models.Book;

@Repository
public interface BooksRepository extends JpaRepository<Book, Long> {

}