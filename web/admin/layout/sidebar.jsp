<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="sidebar">
    <h4>ADMIN PANEL</h4>

    <ul class="nav flex-column px-2">
        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/admin/dashboard.jsp">
                📊 Dashboard
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/admin/books.jsp">
                📚 Quản lý sách
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/admin/users.jsp">
                👤 Quản lý người dùng
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link" href="<%=request.getContextPath()%>/admin/borrow.jsp">
                🔄 Mượn / Trả sách
            </a>
        </li>

        <li class="nav-item mt-3">
            <a class="nav-link logout" href="<%=request.getContextPath()%>/logout">
                🚪 Đăng xuất
            </a>
        </li>
    </ul>
</div>
