<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lab 5 - Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="index.jsp">FPT Polytechnic Lab 5</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav ms-auto">
                    <c:if test="${not empty sessionScope.user}">
                        <li class="nav-item"><span class="nav-link text-white fw-bold">Xin chào: ${sessionScope.user.fullname}</span></li>
                        <li class="nav-item"><a class="nav-link btn btn-danger btn-sm text-white ms-2" href="login?action=logout">Thoát</a></li>
                    </c:if>
                    <c:if test="${empty sessionScope.user}">
                        <li class="nav-item"><a class="nav-link btn btn-light text-primary fw-bold" href="views/login.jsp">Đăng nhập</a></li>
                    </c:if>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-5 text-center">
        <div class="card shadow">
            <div class="card-body py-5">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <h1 class="text-success">Đăng nhập thành công!</h1>
                        <p>Bạn đang ở phiên làm việc (Session) của: <strong>${sessionScope.user.id}</strong></p>
                    </c:when>
                    <c:otherwise>
                        <h1 class="text-secondary">Chưa đăng nhập</h1>
                        <p>Vui lòng đăng nhập để hệ thống ghi nhận Session.</p>
                        <a href="views/login.jsp" class="btn btn-primary">Đăng nhập ngay</a>
                    </c:otherwise>
                </c:choose>
            </div>
            <div class="card-footer text-muted">
                Số lượt khách truy cập (Application Scope): <span class="badge bg-warning text-dark fs-6">${applicationScope.visitors}</span>
            </div>
        </div>
    </div>
</body>
</html>