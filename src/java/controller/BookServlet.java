package controller;

import data.dao.BookDao;
import data.impl.BookImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet(name="BookServlet", urlPatterns={"/books"})
public class BookServlet extends HttpServlet {
    private BookDao bookDao = new BookImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("books", bookDao.findAll());
        req.getRequestDispatcher("book-list.jsp").forward(req, resp);
    }
}