<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<jsp:include page="layout/header.jsp"/>
<jsp:include page="layout/sidebar.jsp"/>

<div class="main-content">
    <h2>👤 Quản lý người dùng</h2>
    <hr>

    <table class="table table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Họ tên</th>
                <th>Vai trò</th>
                <th>Trạng thái</th>
            </tr>
        </thead>

        <tbody>
            <tr>
                <td>1</td>
                <td>admin</td>
                <td>Quản trị viên</td>
                <td>ADMIN</td>
                <td><span class="badge bg-success">Hoạt động</span></td>
            </tr>

            <tr>
                <td>2</td>
                <td>user01</td>
                <td>Nguyễn Văn A</td>
                <td>USER</td>
                <td><span class="badge bg-secondary">Bình thường</span></td>
            </tr>
        </tbody>
    </table>
</div>

</body>
</html>
