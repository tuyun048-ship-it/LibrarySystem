<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${empty book ? '新增图书' : '编辑图书'}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/book/list">图书管理系统</a>
        <a class="nav-link text-white" href="${pageContext.request.contextPath}/book/list">返回列表</a>
    </div>
</nav>

<div class="container mt-4">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">${empty book ? '新增图书' : '编辑图书'}</h4>
                </div>
                <div class="card-body">

                    <!-- 表单 -->
                    <form action="${pageContext.request.contextPath}/book/${empty book ? 'add' : 'update'}"
                          method="post">

                        <!-- 编辑时传ID -->
                        <c:if test="${not empty book}">
                            <input type="hidden" name="bookId" value="${book.bookId}">
                        </c:if>

                        <div class="mb-3">
                            <label class="form-label">书名 *</label>
                            <input type="text" name="bookName" class="form-control"
                                   value="${book.bookName}" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">作者</label>
                            <input type="text" name="author" class="form-control"
                                   value="${book.author}">
                        </div>

                        <div class="mb-3">
                            <label class="form-label">库存数量</label>
                            <input type="number" name="stock" class="form-control"
                                   value="${book.stock != null ? book.stock : 1}">
                        </div>

                        <div class="mb-3">
                            <label class="form-label">分类</label>
                            <select name="category" class="form-select">
                                <option value="Java" ${book.category == 'Java' ? 'selected' : ''}>Java</option>
                                <option value="Python" ${book.category == 'Python' ? 'selected' : ''}>Python</option>
                                <option value="前端" ${book.category == '前端' ? 'selected' : ''}>前端</option>
                                <option value="数据库" ${book.category == '数据库' ? 'selected' : ''}>数据库</option>
                                <option value="其他" ${book.category == '其他' ? 'selected' : ''}>其他</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">库存状态</label>
                            <select name="status" class="form-select">
                                <option value="充足" ${book.status == '充足' ? 'selected' : ''}>充足</option>
                                <option value="紧张" ${book.status == '紧张' ? 'selected' : ''}>紧张</option>
                                <option value="缺货" ${book.status == '缺货' ? 'selected' : ''}>缺货</option>
                            </select>
                        </div>

                        <div class="text-center">
                            <button type="submit" class="btn btn-primary">保存</button>
                            <a href="${pageContext.request.contextPath}/book/list" class="btn btn-secondary">取消</a>
                        </div>
                    </form>

                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>