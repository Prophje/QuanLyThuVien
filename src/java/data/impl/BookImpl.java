package data.impl;

import data.dao.BookDao;
import data.utils.DBConnection;
import model.Book;
import java.sql.*;
import java.util.*;

public class BookImpl implements BookDao {

    @Override
    public List<Book> findAll() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPublisher(rs.getString("publisher"));
                b.setPublishYear(rs.getInt("publish_year"));
                int cid = rs.getInt("category_id");
                if (rs.wasNull()) b.setCategoryId(null); else b.setCategoryId(cid);
                b.setQuantity(rs.getInt("quantity"));
                b.setDescription(rs.getString("description"));
                list.add(b);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Book findById(int id) {
        String sql = "SELECT * FROM books WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Book b = new Book();
                    b.setId(rs.getInt("id"));
                    b.setTitle(rs.getString("title"));
                    b.setAuthor(rs.getString("author"));
                    b.setPublisher(rs.getString("publisher"));
                    b.setPublishYear(rs.getInt("publish_year"));
                    int cid = rs.getInt("category_id");
                    if (rs.wasNull()) b.setCategoryId(null); else b.setCategoryId(cid);
                    b.setQuantity(rs.getInt("quantity"));
                    b.setDescription(rs.getString("description"));
                    return b;
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public boolean insert(Book book) {
        String sql = "INSERT INTO books(title,author,publisher,publish_year,category_id,quantity,description) VALUES(?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getPublisher());
            ps.setInt(4, book.getPublishYear());
            if (book.getCategoryId() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, book.getCategoryId());
            ps.setInt(6, book.getQuantity());
            ps.setString(7, book.getDescription());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE books SET title=?,author=?,publisher=?,publish_year=?,category_id=?,quantity=?,description=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getPublisher());
            ps.setInt(4, book.getPublishYear());
            if (book.getCategoryId() == null) ps.setNull(5, Types.INTEGER);
            else ps.setInt(5, book.getCategoryId());
            ps.setInt(6, book.getQuantity());
            ps.setString(7, book.getDescription());
            ps.setInt(8, book.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM books WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}
