package controller;

import data.dao.BookDao;
import data.impl.BookImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name="BookDeleteServlet", urlPatterns={"/books/delete"})
public class BookDeleteServlet extends HttpServlet {
    private BookDao dao = new BookImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String sid = req.getParameter("id");
        if (sid != null) dao.delete(Integer.parseInt(sid));
        resp.sendRedirect(req.getContextPath() + "/books");
    }
}
