<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>读者列表</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="#">读者管理</a>
        <a class="nav-link text-white" href="${pageContext.request.contextPath}/book/list">图书列表</a>
    </div>
</nav>

<div class="container mt-4">
    <h2 class="mb-4">读者列表</h2>

    <table class="table table-bordered">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>姓名</th>
            <th>借阅证号</th>
            <th>手机号</th>
            <th>状态</th>
            <th>操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${readers}" var="reader">
            <tr>
                <td>${reader.readId}</td>
                <td>${reader.readName}</td>
                <td>${reader.readerNo}</td>
                <td>${reader.phone}</td>
                <td>
                    <c:choose>
                        <c:when test="${reader.status == 1}">
                            <span class="badge bg-success">正常</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge bg-danger">停用</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:if test="${reader.status == 1}">
                        <a href="${pageContext.request.contextPath}/reader/disable/${reader.readId}"
                           class="btn btn-sm btn-warning">停用</a>
                    </c:if>
                    <c:if test="${reader.status == 0}">
                        <a href="${pageContext.request.contextPath}/reader/enable/${reader.readId}"
                           class="btn btn-sm btn-success">启用</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
