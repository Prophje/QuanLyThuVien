package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/dashboard")) {
            request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
        }
        else if (path.equals("/books")) {
            request.getRequestDispatcher("/admin/books.jsp").forward(request, response);
        }
        else if (path.equals("/borrow")) {
            request.getRequestDispatcher("/admin/borrow.jsp").forward(request, response);
        }
    }
}
