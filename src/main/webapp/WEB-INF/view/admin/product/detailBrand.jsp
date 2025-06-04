<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết hãng sản phẩm</title>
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
                <h1 class="mt-4">Quản lí hãng sản phẩm</h1>
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item"><a href="/admin">Trang chủ</a></li>
                    <li class="breadcrumb-item active">Hãng sản phẩm</li>
                </ol>
                <div class="container mt-5">
                    <div class="row">
                        <div class="col-12 mx-auto">
                            <h3>Chi tiết hãng sản phẩm  - ID: ${brand.id}</h3>
                            <hr />
                            <div class="card" style="width: 50%;">
                                <div class="card-header">Thông tin hãng sản phẩm</div>
                                <ul class="list-group list-group-flush">
                                    <li class="list-group-item"><strong>Tên:</strong> ${brand.name}</li>
                                    <li class="list-group-item"><strong>Mô tả:</strong> ${brand.description}</li>
                                    <li class="list-group-item"><strong>Số lượng sản phẩm:</strong> ${brand.getProducts().size()}</li>
                                </ul>
                            </div>
                            <br>
                            <a href="/admin/product/brand" class="btn btn-secondary">Quay lại</a>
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
