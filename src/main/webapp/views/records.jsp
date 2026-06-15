<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>我的借阅记录</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/book/list">图书管理系统</a>
        <div class="navbar-nav ms-auto">
            <span class="nav-link text-white">${sessionScope.reader.readName}</span>
            <a class="nav-link" href="${pageContext.request.contextPath}/book/list">图书列表</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/reader/logout">退出</a>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <h2 class="mb-4">我的借阅记录</h2>

    <!-- 借阅中 vs 历史记录 切换 -->
    <ul class="nav nav-tabs mb-3">
        <li class="nav-item">
            <a class="nav-link ${empty param.type ? 'active' : ''}"
               href="?type=current">借阅中</a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${param.type == 'history' ? 'active' : ''}"
               href="?type=history">历史记录</a>
        </li>
    </ul>

    <table class="table table-bordered">
        <thead class="table-dark">
        <tr>
            <th>记录ID</th>
            <th>图书ID</th>
            <th>借书时间</th>
            <th>应还时间</th>
            <th>还书时间</th>
            <th>状态</th>
            <th>操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${records}" var="record">
            <tr>
                <td>${record.recordId}</td>
                <td>${record.bookId}</td>
                <td><fmt:formatDate value="${record.borrowTime}" pattern="yyyy-MM-dd"/></td>
                <td><fmt:formatDate value="${record.dueTime}" pattern="yyyy-MM-dd"/></td>
                <td>
                    <fmt:formatDate value="${record.returnTime}" pattern="yyyy-MM-dd"/>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${record.status == 0}">
                            <span class="badge bg-warning">借出中</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge bg-secondary">已归还</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:if test="${record.status == 0}">
                        <a href="${pageContext.request.contextPath}/borrow/return/${record.recordId}"
                           class="btn btn-sm btn-success">还书</a>
                        <a href="${pageContext.request.contextPath}/borrow/renew/${record.recordId}"
                           class="btn btn-sm btn-info">续借</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty records}">
            <tr>
                <td colspan="7" class="text-center">暂无借阅记录</td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>

</body>
</html>