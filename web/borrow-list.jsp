<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Borrow List</title></head>
<body>
<h2>Borrow Records</h2>
<a href="../index.jsp">Home</a>
<table border="1">
<tr><th>ID</th><th>User ID</th><th>Book ID</th><th>Borrow Date</th><th>Return Date</th><th>Status</th><th>Action</th></tr>
<c:forEach items="${borrows}" var="br">
<tr>
  <td>${br.id}</td>
  <td>${br.userId}</td>
  <td>${br.bookId}</td>
  <td>${br.borrowDate}</td>
  <td>${br.returnDate}</td>
  <td>${br.status}</td>
  <td>
    <c:if test="${br.status == 'BORROWED'}">
      <form action="" method="post" style="display:inline">
        <input type="hidden" name="action" value="return" />
        <input type="hidden" name="borrowId" value="${br.id}" />
        <input type="date" name="returnDate" required />
        <button type="submit">Return</button>
      </form>
    </c:if>
  </td>
</tr>
</c:forEach>
</table>

<h3>Borrow Book</h3>
<form action="" method="post">
  <input type="hidden" name="action" value="borrow" />
  User ID: <input name="userId" required /><br/>
  Book ID: <input name="bookId" required /><br/>
  Borrow Date: <input type="date" name="borrowDate" value="<%= java.time.LocalDate.now() %>" required /><br/>
  Due Date: <input type="date" name="dueDate" required /><br/>
  <button type="submit">Borrow</button>
</form>
</body>
</html>
