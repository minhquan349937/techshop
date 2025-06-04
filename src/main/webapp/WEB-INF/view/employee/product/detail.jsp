<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết sản phẩm</title>
    <link href="/css/styles.css" rel="stylesheet" />
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
</head>
<body class="sb-nav-fixed">
<jsp:include page="../layout/header.jsp"/>
<div id="layoutSidenav">
    <jsp:include page="../layout/sidebar.jsp"/>
    <div id="layoutSidenav_content">
        <main>
            <div class="container-fluid px-4">
                <h1 class="mt-4">Quản lí sản phẩm</h1>
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item"><a href="/employee">Trang chủ</a></li>
                    <li class="breadcrumb-item active">Sản phẩm</li>
                </ol>
                <div class="container mt-5">
                    <div class="row">
                        <div class="col-12 mx-auto">
                            <h3>Chi tiết sản phẩm - ID: ${product.id}</h3>
                            <hr />
                            <div class="card" style="width: 60%;">
                                <div class="card-header">Thông tin sản phẩm</div>
                                <ul class="list-group list-group-flush">
                                    <li class="list-group-item"><strong>Tên sản phẩm:</strong> ${product.name}</li>
                                    <li class="list-group-item"><strong>Giá:</strong> <fmt:formatNumber value="${product.price}" type="number" /> VNĐ</li>
                                    <li class="list-group-item"><strong>Hãng sản xuất:</strong> ${product.brands.iterator().next().name}</li>
                                    <li class="list-group-item"><strong>Số lượng:</strong> ${product.quantity}</li>
                                    <li class="list-group-item"><strong>Đã bán:</strong> ${product.sold}</li>
                                    <li class="list-group-item"><strong>Mô tả ngắn:</strong> ${product.shortDesc}</li>
                                    <li class="list-group-item"><strong>Mô tả chi tiết:</strong> ${product.detailDesc}</li>
                                    <li class="list-group-item"><strong>Thể loại:</strong>
                                        <c:forEach var="cat" items="${product.categories}">
                                            <span class="badge bg-primary">${cat.name}</span>
                                        </c:forEach>
                                    </li>
                                    <li class="list-group-item">
                                        <strong>Ảnh:</strong><br>
                                        <img src="/images/products/${product.image}" width="120" alt="${product.name}" />
                                    </li>
                                </ul>
                            </div>
                            <br>
                            <a href="/employee/product" class="btn btn-secondary">Quay lại</a>
                        </div>
                    </div>
                </div>
            </div>
        </main>
        <jsp:include page="../layout/footer.jsp"/>
    </div>
</div>
</body>
</html>
