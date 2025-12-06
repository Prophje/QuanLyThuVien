package controller;

import data.dao.BookDao;
import data.impl.BookImpl;
import model.Book;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet(name="BookEditServlet", urlPatterns={"/books/edit"})
public class BookEditServlet extends HttpServlet {
    private BookDao dao = new BookImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String sid = req.getParameter("id");
        if (sid != null) {
            Book b = dao.findById(Integer.parseInt(sid));
            req.setAttribute("book", b);
            req.getRequestDispatcher("../books/book-edit.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/books");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Book b = new Book();
        b.setId(Integer.parseInt(req.getParameter("id")));
        b.setTitle(req.getParameter("title"));
        b.setAuthor(req.getParameter("author"));
        b.setPublisher(req.getParameter("publisher"));
        b.setPublishYear(Integer.parseInt(req.getParameter("publishYear")));
        String cid = req.getParameter("categoryId");
        b.setCategoryId((cid == null || cid.isEmpty())? null : Integer.valueOf(cid));
        b.setQuantity(Integer.parseInt(req.getParameter("quantity")));
        b.setDescription(req.getParameter("description"));
        dao.update(b);
        resp.sendRedirect(req.getContextPath() + "/books");
    }
}
