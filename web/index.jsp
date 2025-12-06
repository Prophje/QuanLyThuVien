<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.User" %>
<%
  User u = (User) session.getAttribute("user");
  if (u == null) {
    response.sendRedirect("login.jsp");
    return;
  }
%>
<html>
<head><title>Library Home</title></head>
<body>
<h2>Welcome, <%= u.getFullName() == null ? u.getUsername() : u.getFullName() %></h2>
<a href="/QuanLyThuVien/books">Quản lý sách</a>
<a href="/QuanLyThuVien/borrow">Mượn - Trả</a>

</body>
</html>
