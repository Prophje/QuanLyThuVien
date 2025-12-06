package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/user/*")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/home")) {
            request.getRequestDispatcher("/user/home.jsp").forward(request, response);
        }
        else if (path.equals("/my-borrow")) {
            request.getRequestDispatcher("/user/my-borrow.jsp").forward(request, response);
        }
    }
}
