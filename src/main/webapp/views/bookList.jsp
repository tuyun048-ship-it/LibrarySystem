<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书列表</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!-- 导航栏 -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="#">图书管理系统</a>
        <div class="navbar-nav ms-auto">
            <span class="nav-link text-white">欢迎，${sessionScope.reader.readName}</span>
            <a class="nav-link" href="${pageContext.request.contextPath}/borrow/myRecords">我的借阅</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/reader/logout">退出</a>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <h2 class="mb-4">图书列表</h2>

    <!-- 搜索框 -->
    <div class="row mb-3">
        <div class="col-md-6">
            <form action="${pageContext.request.contextPath}/book/list" method="get" class="d-flex">
                <input type="text" name="keyword" class="form-control me-2"
                       placeholder="搜索书名或作者" value="${keyword}">
                <button type="submit" class="btn btn-outline-primary">搜索</button>
            </form>
        </div>
        <div class="col-md-6 text-end">
            <a href="${pageContext.request.contextPath}/book/addPage" class="btn btn-success">+ 新增图书</a>
        </div>
    </div>

    <!-- 错误提示 -->
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-warning">${sessionScope.error}</div>
        <% session.removeAttribute("error"); %>
    </c:if>

    <!-- 图书表格 -->
    <table class="table table-bordered table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>书名</th>
            <th>作者</th>
            <th>库存</th>
            <th>分类</th>
            <th>操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${books}" var="book">
            <tr>
                <td>${book.bookId}</td>
                <td>${book.bookName}</td>
                <td>${book.author}</td>
                <td>
                    <c:choose>
                        <c:when test="${book.stock > 0}">
                            <span class="badge bg-success">${book.stock}本</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge bg-danger">无库存</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>${book.category}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/book/editPage/${book.bookId}"
                       class="btn btn-sm btn-warning">编辑</a>
                    <a href="${pageContext.request.contextPath}/book/delete/${book.bookId}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('确定删除吗？')">删除</a>
                    <c:if test="${book.stock > 0}">
                        <form action="${pageContext.request.contextPath}/borrow/add"
                              method="post" style="display:inline">
                            <input type="hidden" name="bookId" value="${book.bookId}">
                            <button type="submit" class="btn btn-sm btn-primary">借书</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>

        <!-- 没有数据时显示 -->
        <c:if test="${empty books}">
            <tr>
                <td colspan="6" class="text-center">暂无图书数据</td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>

</body>
</html>