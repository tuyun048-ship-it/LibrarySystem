<%--
  Created by IntelliJ IDEA.
  User: xumengran
  Date: 2026-06-15
  Time: 2:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>读者注册</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
  <div class="row justify-content-center">
    <div class="col-md-5">
      <div class="card shadow">
        <div class="card-header bg-success text-white">
          <h4 class="mb-0">读者注册</h4>
        </div>
        <div class="card-body">

          <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
          </c:if>

          <form action="${pageContext.request.contextPath}/reader/register" method="post">
            <div class="mb-3">
              <label class="form-label">姓名 *</label>
              <input type="text" name="readName" class="form-control" required>
            </div>
            <div class="mb-3">
              <label class="form-label">手机号 *</label>
              <input type="tel" name="phone" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-success w-100">立即注册</button>
          </form>

          <div class="text-center mt-3">
            <a href="${pageContext.request.contextPath}/index.jsp">已有账号？去登录</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

</body>
</html>
