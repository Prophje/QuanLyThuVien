<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<jsp:include page="layout/header.jsp"/>
<jsp:include page="layout/sidebar.jsp"/>

<div class="main-content">
    <h2>📚 Quản lý sách</h2>
    <hr>

    <a href="#" class="btn btn-primary mb-3">➕ Thêm sách</a>

    <table class="table table-bordered table-hover">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Tên sách</th>
                <th>Tác giả</th>
                <th>Số lượng</th>
                <th>Hành động</th>
            </tr>
        </thead>

        <tbody>
            <tr>
                <td>1</td>
                <td>Java Programming</td>
                <td>James Gosling</td>
                <td>5</td>
                <td>
                    <a href="#" class="btn btn-sm btn-warning">✏️ Sửa</a>
                    <a href="#" class="btn btn-sm btn-danger">🗑 Xoá</a>
                </td>
            </tr>

            <tr>
                <td>2</td>
                <td>Database System</td>
                <td>Silberschatz</td>
                <td>3</td>
                <td>
                    <a href="#" class="btn btn-sm btn-warning">✏️ Sửa</a>
                    <a href="#" class="btn btn-sm btn-danger">🗑 Xoá</a>
                </td>
            </tr>
        </tbody>
    </table>
</div>

</body>
</html>
