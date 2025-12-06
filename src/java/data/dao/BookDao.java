package data.dao;

import java.util.List;
import model.Book;

public interface BookDao {
    List<Book> findAll();
    Book findById(int id);
    boolean insert(Book book);
    boolean update(Book book);
    boolean delete(int id);
}
