<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Book" %>
<%
  Book b = (Book) request.getAttribute("book");
  if (b == null) {
    response.sendRedirect(request.getContextPath() + "/books");
    return;
  }
%>
<html>
<head><title>Sửa sách</title></head>
<body>
<h2>Sửa sách</h2>
<form action="edit" method="post">
    <input type="hidden" name="id" value="<%= b.getId() %>" />
    Title: <input name="title" value="<%= b.getTitle() %>" required /><br/>
    Author: <input name="author" value="<%= b.getAuthor() %>" /><br/>
    Publisher: <input name="publisher" value="<%= b.getPublisher() %>" /><br/>
    Year: <input name="publishYear" value="<%= b.getPublishYear() %>" /><br/>
    Category ID: <input name="categoryId" value="<%= b.getCategoryId() == null ? "" : b.getCategoryId() %>" /><br/>
    Quantity: <input name="quantity" value="<%= b.getQuantity() %>" /><br/>
    Description:<br/>
    <textarea name="description" rows="4" cols="50"><%= b.getDescription() %></textarea><br/>
    <button type="submit">Update</button>
</form>
</body>
</html>
