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
    <title>Sản phẩm</title>
    <link href="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/style.min.css" rel="stylesheet" />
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
                <h1 class="mt-4">Quản lý sản phẩm</h1>
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item"><a href="/admin">Quản lý sản phẩm</a></li>
                    <li class="breadcrumb-item active">Sản phẩm</li>
                </ol>

                <div class="row mt-5">
                    <!-- Cột Category -->
                    <div class="col-md-3">
                        <h5>Quản lý</h5>
                        <div class="d-grid gap-2">
                            <a href="/admin/product/category" class="btn btn-outline-primary">Quản lý loại sản phẩm</a>
                        </div>
                        <div class="d-grid gap-2 mt-2">
                            <a href="/admin/product/brand" class="btn btn-outline-primary">Quản lý hãng sản phẩm</a>
                        </div>
                    </div>

                    <!-- Cột Table -->
                    <div class="col-md-9">
                        <div class="d-flex justify-content-between align-items-center">
                            <h3>Danh sách sản phẩm</h3>
                            <a href="/admin/product/create" class="btn btn-primary">Thêm sản phẩm</a>
                        </div>
                        <hr />
                        <table class="table table-bordered table-hover">
                            <thead>
                            <tr>
                                <th>ID</th>
                                <th>Tên sản phẩm</th>
                                <th>Hãng sản xuất</th>
                                <th>Giá</th>
                                <th>Số lượng còn lại</th>
                                <th>Đã bán</th>
                                <th>Hành động</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:if test="${totalPages == 0}">
                                <div>Không tìm thấy laptop</div>
                            </c:if>
                            <c:forEach var="product" items="${products}">
                                <tr>
                                    <td>${product.id}</td>
                                    <td>${product.name}</td>
                                    <td>${product.brands.iterator().next().name}</td>
                                    <td><fmt:formatNumber value="${product.price}" type="number"/> VND</td>
                                    <td>${product.quantity}</td>
                                    <td>${product.sold}</td>
                                    <td>
                                        <a href="/admin/product/${product.id}" class="btn btn-success btn-sm">Xem chi tiết</a>
                                        <a href="/admin/product/update/${product.id}" class="btn btn-secondary btn-sm">Cập nhật</a>
                                        <a href="/admin/product/delete/${product.id}" class="btn btn-danger btn-sm">Xóa</a>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <nav aria-label="Page navigation example">
                            <ul class="pagination justify-content-center">
                                <li class="page-item">
                                    <a class="${1 eq currentPage ? 'disabled page-link':'page-link'}"
                                       href="/admin/product?page=${currentPage - 1}"
                                       aria-label="Previous">
                                        <span aria-hidden="true">&laquo;</span>
                                    </a>
                                </li>
                                <c:forEach begin="0" end="${totalPages - 1}" varStatus="loop">
                                    <a class="${(loop.index + 1) eq currentPage ? 'active page-link':'page-link'}"
                                       href="/admin/product?page=${loop.index + 1}">
                                            ${loop.index + 1}
                                    </a>

                                </c:forEach>
                                <li class="page-item">
                                    <a class="${totalPages eq currentPage ? 'disabled page-link':'page-link'}"
                                       href="/admin/product?page=${currentPage + 1}"
                                       aria-label="Next">
                                        <span aria-hidden="true">&raquo;</span>
                                    </a>
                                </li>
                            </ul>
                        </nav>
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
<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js"
        crossorigin="anonymous"></script>
<script src="/js/chart-area-demo.js"></script>
<script src="/js/chart-bar-demo.js"></script>
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
        crossorigin="anonymous"></script>
<script src="/js/datatables-simple-demo.js"></script>
</body>
</html>
