<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<c:if test="${not empty error}">
  <div style="color:red">${error}</div>
</c:if>
<form action="login" method="post">
    Username: <input name="username" required /><br/>
    Password: <input name="password" type="password" required /><br/>
    <button type="submit">Login</button>
</form>
</body>
</html>
