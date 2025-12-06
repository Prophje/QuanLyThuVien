<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Thêm sách</title></head>
<body>
<h2>Thêm sách</h2>
<form action="add" method="post">
    Title: <input name="title" required /><br/>
    Author: <input name="author" /><br/>
    Publisher: <input name="publisher" /><br/>
    Year: <input name="publishYear" value="2024" /><br/>
    Category ID: <input name="categoryId" /><br/>
    Quantity: <input name="quantity" value="1" /><br/>
    Description:<br/>
    <textarea name="description" rows="4" cols="50"></textarea><br/>
    <button type="submit">Save</button>
</form>
</body>
</html>
