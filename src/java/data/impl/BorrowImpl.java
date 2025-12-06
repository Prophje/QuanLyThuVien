package data.impl;

import data.dao.BorrowDao;
import data.utils.DBConnection;
import model.BorrowRecord;
import java.sql.*;
import java.util.*;
import java.sql.Date;


public class BorrowImpl implements BorrowDao {

    @Override
    public List<BorrowRecord> findAll() {
        List<BorrowRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records ORDER BY borrow_date DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                BorrowRecord br = new BorrowRecord();
                br.setId(rs.getInt("id"));
                br.setUserId(rs.getInt("user_id"));
                br.setBookId(rs.getInt("book_id"));
                br.setBorrowDate(rs.getDate("borrow_date"));
                br.setReturnDate(rs.getDate("return_date"));
                br.setStatus(rs.getString("status"));
                list.add(br);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public boolean borrowBook(int userId, int bookId, Date borrowDate, Date dueDate) {
        String insert = "INSERT INTO borrow_records(user_id, book_id, borrow_date, return_date, status) VALUES(?,?,?,?,?)";
        String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE id=? AND quantity>0";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement psUpd = c.prepareStatement(updateQty)) {
                psUpd.setInt(1, bookId);
                int updated = psUpd.executeUpdate();
                if (updated == 0) { c.rollback(); return false; } // not enough qty
            }
            try (PreparedStatement psIns = c.prepareStatement(insert)) {
                psIns.setInt(1, userId);
                psIns.setInt(2, bookId);
                psIns.setDate(3, borrowDate);
                psIns.setDate(4, dueDate);
                psIns.setString(5, "BORROWED");
                psIns.executeUpdate();
            }
            c.commit();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    @Override
    public boolean returnBook(int borrowId, Date returnDate) {
        String updBorrow = "UPDATE borrow_records SET return_date=?, status='RETURNED' WHERE id=?";
        String getBookId = "SELECT book_id FROM borrow_records WHERE id=?";
        String updQty = "UPDATE books SET quantity = quantity + 1 WHERE id=?";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            int bookId = -1;
            try (PreparedStatement psGet = c.prepareStatement(getBookId)) {
                psGet.setInt(1, borrowId);
                try (ResultSet rs = psGet.executeQuery()) {
                    if (rs.next()) bookId = rs.getInt("book_id");
                    else { c.rollback(); return false; }
                }
            }
            try (PreparedStatement psUpdBorrow = c.prepareStatement(updBorrow)) {
                psUpdBorrow.setDate(1, returnDate);
                psUpdBorrow.setInt(2, borrowId);
                psUpdBorrow.executeUpdate();
            }
            try (PreparedStatement psUpdQty = c.prepareStatement(updQty)) {
                psUpdQty.setInt(1, bookId);
                psUpdQty.executeUpdate();
            }
            c.commit();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
