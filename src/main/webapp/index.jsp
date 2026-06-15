<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>图书管理系统</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container">
    <div class="row justify-content-center" style="margin-top: 150px;">
        <div class="col-md-4">
            <div class="card shadow">
                <div class="card-header bg-primary text-white text-center">
                    <h4>📚 图书管理系统</h4>
                </div>
                <div class="card-body">

                    <!-- 错误提示 -->
                    <%
                        String error = (String) session.getAttribute("error");
                        if (error != null) {
                            out.println("<div class='alert alert-danger'>" + error + "</div>");
                            session.removeAttribute("error");
                        }
                        String success = (String) session.getAttribute("success");
                        if (success != null) {
                            out.println("<div class='alert alert-success'>" + success + "</div>");
                            session.removeAttribute("success");
                        }
                    %>

                    <!-- 登录表单 -->
                    <form action="${pageContext.request.contextPath}/reader/login" method="post">
                        <div class="mb-3">
                            <label class="form-label">借阅证号</label>
                            <input type="text" name="readerNo" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">手机号</label>
                            <input type="text" name="phone" class="form-control" required>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">登录</button>
                    </form>

                    <hr>
                    <div class="text-center">
                        <a href="${pageContext.request.contextPath}/reader/registerPage">还没有账号？立即注册</a>
                    </div>

                    <div class="mt-3 text-center text-muted small">
                        <p>测试账号：LIB20240001 / 13800138001</p>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>