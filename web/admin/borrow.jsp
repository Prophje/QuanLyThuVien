<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<jsp:include page="layout/header.jsp"/>
<jsp:include page="layout/sidebar.jsp"/>

<div class="main-content">
    <h2>🔄 Quản lý mượn – trả</h2>
    <hr>

    <table class="table table-bordered">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Người mượn</th>
                <th>Sách</th>
                <th>Ngày mượn</th>
                <th>Hạn trả</th>
                <th>Trạng thái</th>
            </tr>
        </thead>

        <tbody>
            <tr>
                <td>1</td>
                <td>Nguyễn Văn A</td>
                <td>Java Programming</td>
                <td>01/12/2025</td>
                <td>15/12/2025</td>
                <td><span class="badge bg-warning">Đang mượn</span></td>
            </tr>

            <tr>
                <td>2</td>
                <td>Trần Thị B</td>
                <td>Database System</td>
                <td>20/11/2025</td>
                <td>01/12/2025</td>
                <td><span class="badge bg-danger">Quá hạn</span></td>
            </tr>
        </tbody>
    </table>
</div>

</body>
</html>
