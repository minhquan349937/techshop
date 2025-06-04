<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
    <meta name="description" content="Dự án laptopshop" />
    <meta name="author" content="" />
    <title>Cập nhật thông tin</title>
    <link href="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/style.min.css"
          rel="stylesheet" />
    <link href="/css/styles.css" rel="stylesheet" />
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
            crossorigin="anonymous"></script>
</head>

<body class="sb-nav-fixed">
<jsp:include page="../layout/header.jsp" />
<div id="layoutSidenav">
    <jsp:include page="../layout/sidebar.jsp" />
    <div id="layoutSidenav_content">
        <main>
            <div class="container my-5">
                <div class="card shadow p-4 col-md-6 mx-auto">
                    <h4 class="mb-4 text-center">Thông tin cá nhân</h4>
                    <%--@elvariable id="user" type="com.example.techshop.domain.User"--%>
                    <form:form method="post" action="/employee/update-info" modelAttribute="user"
                               enctype="multipart/form-data">

                        <!-- ID (hidden) -->
                        <form:hidden path="id"/>

                        <!-- Họ và tên -->
                        <div class="mb-3">
                            <label class="form-label">Họ và tên:</label>
                            <form:input path="fullName" class="form-control"/>
                            <form:errors path="fullName" cssClass="invalid-feedback d-block"/>
                        </div>

                        <!-- Email -->
                        <div class="mb-3">
                            <label class="form-label">Email:</label>
                            <form:input path="email" class="form-control" type="email"/>
                            <form:errors path="email" cssClass="invalid-feedback d-block"/>
                        </div>

                        <!-- Số điện thoại -->
                        <div class="mb-3">
                            <label class="form-label">Số điện thoại:</label>
                            <form:input path="phone" class="form-control"/>
                            <form:errors path="phone" cssClass="invalid-feedback d-block"/>
                        </div>

                        <!-- Địa chỉ -->
                        <div class="mb-3">
                            <label class="form-label">Địa chỉ:</label>
                            <form:input path="address" class="form-control"/>
                            <form:errors path="address" cssClass="invalid-feedback d-block"/>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Cập nhật thông tin</button>
                    </form:form>
                </div>
            </div>
        </main>
        <jsp:include page="../layout/footer.jsp" />
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>
<script src="js/scripts.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js"
        crossorigin="anonymous"></script>
<script src="js/chart-area-demo.js"></script>
<script src="js/chart-bar-demo.js"></script>
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
        crossorigin="anonymous"></script>
<script src="js/datatables-simple-demo.js"></script>
</body>

</html>