<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Danh sách sách</title></head>
<body>
<h2>Danh sách sách</h2>
<a href="../index.jsp">Home</a> | <a href="add">Thêm sách</a>
<table border="1" cellpadding="5" cellspacing="0">
<tr><th>ID</th><th>Title</th><th>Author</th><th>Publisher</th><th>Year</th><th>Qty</th><th>Hành động</th></tr>
<c:forEach items="${books}" var="b">
<tr>
  <td>${b.id}</td>
  <td>${b.title}</td>
  <td>${b.author}</td>
  <td>${b.publisher}</td>
  <td>${b.publishYear}</td>
  <td>${b.quantity}</td>
  <td>
    <a href="edit?id=${b.id}">Sửa</a> |
    <a href="delete?id=${b.id}" onclick="return confirm('Xóa?')">Xóa</a>
  </td>
</tr>
</c:forEach>
</table>
</body>
</html>
