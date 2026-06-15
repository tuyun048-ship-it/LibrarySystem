<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>借阅管理</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/book/list">图书管理系统</a>
        <div class="navbar-nav ms-auto">
            <span class="nav-link text-white">欢迎，${sessionScope.reader.readName}</span>
            <a class="nav-link" href="${pageContext.request.contextPath}/book/list">图书列表</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/borrow/myRecords">我的借阅</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/reader/logout">退出</a>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <h2 class="mb-4">借阅管理</h2>

    <!-- 提示信息 -->
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-danger alert-dismissible fade show">
                ${sessionScope.error}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% session.removeAttribute("error"); %>
    </c:if>

    <div class="row">
        <!-- 快捷操作 -->
        <div class="col-md-6">
            <div class="card">
                <div class="card-header bg-info text-white">
                    <h5 class="mb-0">借阅须知</h5>
                </div>
                <div class="card-body">
                    <ul>
                        <li>每位读者最多可借阅 <strong>5本</strong> 图书</li>
                        <li>借阅期限为 <strong>30天</strong></li>
                        <li>可续借一次，延长 <strong>15天</strong></li>
                        <li>超期图书需先归还才能续借</li>
                        <li>不能重复借阅同一本书</li>
                    </ul>
                    <a href="${pageContext.request.contextPath}/book/list" class="btn btn-primary w-100">
                        前往图书列表借书
                    </a>
                </div>
            </div>
        </div>

        <!-- 当前借阅概览 -->
        <div class="col-md-6">
            <div class="card">
                <div class="card-header bg-warning">
                    <h5 class="mb-0">我的借阅概况</h5>
                </div>
                <div class="card-body text-center">
                    <a href="${pageContext.request.contextPath}/borrow/myRecords" class="btn btn-outline-primary btn-lg">
                        查看我的借阅记录
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>