package controller;

import data.dao.BorrowDao;
import data.impl.BorrowImpl;
import model.BorrowRecord;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet(name="BorrowServlet", urlPatterns={"/borrows"})
public class BorrowServlet extends HttpServlet {
    private BorrowDao dao = new BorrowImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("borrows", dao.findAll());
        req.getRequestDispatcher("borrow-list.jsp").forward(req, resp);
    }

    // Actions: borrow or return via POST with parameter action=borrow/return
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("borrow".equals(action)) {
            int userId = Integer.parseInt(req.getParameter("userId"));
            int bookId = Integer.parseInt(req.getParameter("bookId"));
            Date borrowDate = Date.valueOf(req.getParameter("borrowDate"));
            Date dueDate = Date.valueOf(req.getParameter("dueDate"));
            dao.borrowBook(userId, bookId, borrowDate, dueDate);
        } else if ("return".equals(action)) {
            int borrowId = Integer.parseInt(req.getParameter("borrowId"));
            Date returnDate = Date.valueOf(req.getParameter("returnDate"));
            dao.returnBook(borrowId, returnDate);
        }
        resp.sendRedirect(req.getContextPath() + "/borrows");
    }
}
