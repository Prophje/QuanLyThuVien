package controller;

import data.dao.BookDao;
import data.impl.BookImpl;
import model.Book;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet(name="BookAddServlet", urlPatterns={"/books/add"})
public class BookAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BookDao dao = new BookImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // forward đến trang add (đường dẫn tính từ context root)
        req.getRequestDispatcher("/books/book-add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // đảm bảo đọc đúng ký tự UTF-8
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        Book b = new Book();
        b.setTitle(trimOrNull(req.getParameter("title")));
        b.setAuthor(trimOrNull(req.getParameter("author")));
        b.setPublisher(trimOrNull(req.getParameter("publisher")));

        // parse publish year an toàn
        String sYear = trimOrNull(req.getParameter("publishYear"));
        int publishYear = 0;
        try {
            if (sYear != null && !sYear.isEmpty()) publishYear = Integer.parseInt(sYear);
        } catch (NumberFormatException ex) {
            publishYear = 0;
        }
        b.setPublishYear(publishYear);

        // categoryId có thể null
        String cid = trimOrNull(req.getParameter("categoryId"));
        if (cid == null || cid.isEmpty()) {
            b.setCategoryId(null);
        } else {
            try {
                b.setCategoryId(Integer.valueOf(cid));
            } catch (NumberFormatException ex) {
                b.setCategoryId(null);
            }
        }

        // quantity an toàn
        String sQty = trimOrNull(req.getParameter("quantity"));
        int qty = 1;
        try {
            if (sQty != null && !sQty.isEmpty()) qty = Integer.parseInt(sQty);
        } catch (NumberFormatException ex) {
            qty = 1;
        }
        b.setQuantity(qty);

        b.setDescription(trimOrNull(req.getParameter("description")));

        boolean ok = dao.insert(b);
        if (!ok) {
            // nếu insert lỗi, trả về trang add với thông báo (đơn giản)
            req.setAttribute("error", "Không thể thêm sách. Vui lòng thử lại.");
            req.getRequestDispatcher("/books/book-add.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/books");
    }

    private String trimOrNull(String s) {
        if (s == null) return null;
        s = s.trim();
        return s.isEmpty() ? null : s;
    }
}
