package data.dao;

import java.util.List;
import model.BorrowRecord;

public interface BorrowDao {
    List<BorrowRecord> findAll();
    boolean borrowBook(int userId, int bookId, java.sql.Date borrowDate, java.sql.Date dueDate);
    boolean returnBook(int borrowId, java.sql.Date returnDate);
}
