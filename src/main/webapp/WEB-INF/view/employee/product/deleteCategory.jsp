<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8" />
    <title>Xóa thể loại</title>
    <link href="/css/styles.css" rel="stylesheet" />
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
</head>

<body class="sb-nav-fixed">
<jsp:include page="../layout/header.jsp" />
<div id="layoutSidenav">
    <jsp:include page="../layout/sidebar.jsp" />
    <div id="layoutSidenav_content">
        <main>
            <div class="container-fluid px-4">
                <h1 class="mt-4">Quản lí thể loại</h1>
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item"><a href="/employee">Trang chủ</a></li>
                    <li class="breadcrumb-item active">Thể loại</li>
                </ol>
                <div class="mt-5">
                    <div class="row">
                        <div class="col-12 mx-auto">
                            <h3>Xóa thể loại có ID = ${id}</h3>
                            <hr />
                            <div class="alert alert-danger">
                                Bạn có chắc muốn xóa thể loại này?
                            </div>
                            <%--@elvariable id="categoryDelete" type="com.example.techshop.domain.Category"--%>
                            <form:form method="post" action="/employee/product/deleteCategory" modelAttribute="categoryDelete">
                                <div style="display: none;">
                                    <form:input path="id" value="${id}" />
                                </div>
                                <button class="btn btn-danger">Xác nhận</button>
                                <a href="/employee/product/category" class="btn btn-secondary">Quay lại</a>
                            </form:form>
                        </div>
                    </div>
                </div>
            </div>
        </main>
        <jsp:include page="../layout/footer.jsp" />
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>
<script src="/js/scripts.js"></script>
</body>
</html>
