<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang chủ - TechShop</title>

    <!-- Google Web Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link
            href="https://fonts.googleapis.com/css2?family=Open+Sans:wght@400;600&family=Raleway:wght@600;800&display=swap"
            rel="stylesheet">

    <!-- Icon Font Stylesheet -->
    <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.15.4/css/all.css" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css"
          rel="stylesheet">

    <!-- Libraries Stylesheet -->
    <link href="/client/lib/lightbox/css/lightbox.min.css" rel="stylesheet">
    <link href="/client/lib/owlcarousel/assets/owl.carousel.min.css" rel="stylesheet">


    <!-- Customized Bootstrap Stylesheet -->
    <link href="/client/css/bootstrap.min.css" rel="stylesheet">

    <!-- Template Stylesheet -->
    <link href="/client/css/style.css" rel="stylesheet">
    <style>
        .page-link.disabled {
            color: var(--bs-pagination-disabled-color);
            pointer-events: none;
            background-color: var(--bs-pagination-disabled-bg);
        }
    </style>
    <link rel="stylesheet" href="/css/search.css">

</head>

<body>

<!-- Spinner Start -->
<div id="spinner"
     class="show w-100 vh-100 bg-white position-fixed translate-middle top-50 start-50  d-flex align-items-center justify-content-center">
    <div class="spinner-grow text-primary" role="status"></div>
</div>
<!-- Spinner End -->

<jsp:include page="../layout/header.jsp" />










<div class="container-fluid fruite py-5 mt-5">
    <div class="container py-5">
        <div class="row g-4 mb-5">
            <div>
                <nav aria-label="breadcrumb">
                    <ol class="breadcrumb">
                        <li class="breadcrumb-item"><a href="/">Trang chủ</a></li>
                        <li class="breadcrumb-item active" aria-current="page">Danh Sách Sản Phẩm</li>
                    </ol>
                </nav>
            </div>
            <div class="row g-4">
                <div class="col-5 col-md-3">
                    <div class="row g-4">
                        <div class="col-12" id="categoryFilter">
                            <div class="mb-2"><b>Danh mục sản phẩm</b></div>
                            <c:forEach var="category" items="${categories}">
                                <div class="form-check form-check-inline">
                                    <input class="form-check-input" type="checkbox"
                                           name="category"
                                           id="category-${category.id}"
                                           value="${category.name}">
                                    <label class="form-check-label" for="category-${category.name}">
                                            ${category.name}
                                    </label>
                                </div>
                            </c:forEach>
                        </div>
                        <div class="col-12" id="brandFilter">
                            <div class="mb-2"><b>Danh mục thương hiệu</b></div>
                            <c:forEach var="brand" items="${brands}">
                                <div class="form-check form-check-inline">
                                    <input class="form-check-input" type="checkbox"
                                           name="brand"
                                           id="brand-${brand.id}"
                                           value="${brand.name}">
                                    <label class="form-check-label" for="brand-${brand.name}">
                                            ${brand.name}
                                    </label>
                                </div>
                            </c:forEach>
                        </div>
                        <div class="col-12">
                            <div class="mb-2"><b>Sắp xếp theo giá</b></div>
                            <select class="form-select" id="sortPrice">
                                <option value="">-- Chọn --</option>
                                <option value="asc" ${param.sort == 'asc' ? 'selected' : ''}>Giá tăng dần</option>
                                <option value="desc" ${param.sort == 'desc' ? 'selected' : ''}>Giá giảm dần</option>
                            </select>
                        </div>
                        <div class="col-12">
                            <button
                                    class="btn border-secondary rounded-pill px-4 py-3 text-primary text-uppercase mb-4"
                                    id="btnFilter">
                                Lọc Sản phẩm
                            </button>
                        </div>
                    </div>
                </div>
                <div class="col-7 col-md-9 mx-auto">
                    <div class="row g-4 justify-content-center">
                        <c:choose>
                            <c:when test="${totalPages == 0}">
                                <div class="text-danger text-center">Không tìm thấy sản phẩm</div>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="product" items="${products}">
                                    <div class="col-12 col-sm-6 col-lg-4 d-flex">
                                        <div class="card w-100 border-secondary h-100 d-flex flex-column">
                                            <div class="position-relative" style="height: 200px; overflow: hidden;">
                                                <img src="/images/products/${product.image}"
                                                     class="img-fluid w-100 h-100 object-fit-cover rounded-top"
                                                     alt="${product.name}">
                                                <div class="text-white bg-secondary px-3 py-1 rounded position-absolute"
                                                     style="top: 10px; left: 10px;">Sản phẩm</div>
                                            </div>
                                            <div class="card-body d-flex flex-column justify-content-between flex-grow-1">
                                                <a href="/product/${product.id}" class="text-decoration-none text-dark">
                                                    <h5 class="fw-bold" style="font-size: 15px;">${product.name}</h5>
                                                </a>
                                                <p style="font-size: 13px;">${product.shortDesc}</p>
                                                <p class="text-dark fw-bold mb-3" style="font-size: 15px;">
                                                    <fmt:formatNumber type="number" value="${product.price}" /> VND
                                                </p>
                                                <form method="post" action="/add-product-to-cart/${product.id}">
                                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                                    <button class="btn btn-outline-primary rounded-pill w-100">
                                                        <i class="fa fa-shopping-bag me-2"></i> Thêm vào giỏ hàng
                                                    </button>
                                                </form>
                                            </div>
                                        </div>
                                    </div>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <!-- PHÂN TRANG -->
                    <c:if test="${totalPages > 0}">
                        <nav class="mt-5">
                            <ul class="pagination justify-content-center d-flex flex-row">
                                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                    <a class="page-link" href="/products?page=${currentPage - 1}${queryString}" aria-label="Previous">
                                        <span aria-hidden="true">&laquo;</span>
                                    </a>
                                </li>

                                <c:forEach begin="1" end="${totalPages}" var="i">
                                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                                        <a class="page-link" href="/products?page=${i}${queryString}">${i}</a>
                                    </li>
                                </c:forEach>

                                <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                    <a class="page-link" href="/products?page=${currentPage + 1}${queryString}" aria-label="Next">
                                        <span aria-hidden="true">&raquo;</span>
                                    </a>
                                </li>
                            </ul>
                        </nav>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/feature.jsp" />

<jsp:include page="../layout/footer.jsp" />


<!-- Back to Top -->
<a href="#" class="btn btn-primary border-3 border-primary rounded-circle back-to-top"><i
        class="fa fa-arrow-up"></i></a>


<!-- JavaScript Libraries -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="/client/lib/easing/easing.min.js"></script>
<script src="/client/lib/waypoints/waypoints.min.js"></script>
<script src="/client/lib/lightbox/js/lightbox.min.js"></script>
<script src="/client/lib/owlcarousel/owl.carousel.min.js"></script>

<!-- Template Javascript -->
<script src="/client/js/main.js"></script>
</body>

</html>