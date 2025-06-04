<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <title>Cập nhật sản phẩm</title>
    <link href="/css/styles.css" rel="stylesheet" />
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <script>
        $(document).ready(() => {
            $("#avatarFile").change(function (e) {
                const imgURL = URL.createObjectURL(e.target.files[0]);
                $("#avatarPreview").attr("src", imgURL).show();
            });
        });
    </script>
</head>
<body>
<jsp:include page="../layout/header.jsp" />
<div id="layoutSidenav">
    <jsp:include page="../layout/sidebar.jsp" />
    <div id="layoutSidenav_content">
        <main>
            <div class="container-fluid px-4">
                <h1 class="mt-4">Cập nhật sản phẩm</h1>
                <%--@elvariable id="productUpdate" type="com.example.techshop.domain.Product"--%>
                <form:form method="post" action="/employee/product/update" modelAttribute="productUpdate"
                           class="row" enctype="multipart/form-data">

                    <!-- ID (hidden or disabled) -->
                    <form:hidden path="id" />

                    <!-- Name -->
                    <div class="mb-3 col-md-6">
                        <label class="form-label">Tên sản phẩm:</label>
                        <form:input path="name" class="form-control" />
                        <form:errors path="name" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- Price -->
                    <div class="mb-3 col-md-6">
                        <label class="form-label">Giá:</label>
                        <form:input path="price" class="form-control" type="number" step="0.01" />
                        <form:errors path="price" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- Quantity -->
                    <div class="mb-3 col-md-6">
                        <label class="form-label">Số lượng:</label>
                        <form:input path="quantity" class="form-control" type="number" />
                        <form:errors path="quantity" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- Short Description -->
                    <div class="mb-3 col-12">
                        <label class="form-label">Mô tả ngắn:</label>
                        <form:textarea path="shortDesc" class="form-control" rows="2" />
                        <form:errors path="shortDesc" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- Detail Description -->
                    <div class="mb-3 col-12">
                        <label class="form-label">Mô tả chi tiết:</label>
                        <form:textarea path="detailDesc" class="form-control" rows="4" />
                        <form:errors path="detailDesc" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- Avatar -->
                    <div class="mb-3 col-md-6">
                        <label for="avatarFile" class="form-label">Ảnh:</label>
                        <input class="form-control" type="file" id="avatarFile"
                               accept=".png, .jpg, .jpeg" name="File" />
                        <c:if test="${not empty productUpdate.image}">
                            <img src="${productUpdate.image}" id="avatarPreview"
                                 style="max-height: 250px;" class="mt-2" />
                        </c:if>
                    </div>

                    <!-- Categories -->
                    <div class="mb-3 col-12">
                        <label class="form-label">Thể loại:</label>
                        <form:checkboxes path="categories" items="${categories}" itemValue="id" itemLabel="name"
                                         cssClass="form-check-input me-1" />
                        <form:errors path="categories" cssClass="invalid-feedback d-block" />
                    </div>

                    <!-- brands -->
                    <div class="mb-3 col-12">
                        <label class="form-label">Hãng sản xuất:</label>
                        <form:checkboxes path="brands" items="${brands}" itemValue="id" itemLabel="name"
                                         cssClass="form-check-input me-1" />
                        <form:errors path="brands" cssClass="invalid-feedback d-block" />
                    </div>

                    <div class="col-12 mt-3">
                        <button type="submit" class="btn btn-warning">Cập nhật</button>
                        <a href="/employee/product" class="btn btn-secondary">Quay lại</a>
                    </div>
                </form:form>
            </div>
        </main>
        <jsp:include page="../layout/footer.jsp" />
    </div>
</div>
</body>
</html>
