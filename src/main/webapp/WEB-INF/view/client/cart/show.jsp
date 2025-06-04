<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="utf-8">
    <title>Giỏ hàng</title>
    <!-- Trong <head> của show.jsp -->
    <meta name="_csrf" content="${_csrf.token}" />
    <meta name="_csrf_header" content="${_csrf.headerName}" />
    <meta content="width=device-width, initial-scale=1.0" name="viewport">
    <meta content="" name="keywords">
    <meta content="" name="description">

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
    <link rel="stylesheet" href="/css/search.css">
</head>

<body>

<!-- Spinner Start -->
<div id="spinner"
     class="show w-100 vh-100 bg-white position-fixed translate-middle top-50 start-50  d-flex align-items-center justify-content-center">
    <div class="spinner-grow text-primary" role="status"></div>
</div>
<!-- Spinner End -->


<!-- Navbar start -->
<jsp:include page="../layout/header.jsp" />
<!-- Navbar End -->


<!-- Cart Page Start -->
<div class="container-fluid py-5">
    <div class="container py-5">
        <div>
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item"><a href="/">Trang chủ</a></li>
                    <li class="breadcrumb-item active">Giỏ hàng</li>
                </ol>
            </nav>
        </div>
        <div class="table-responsive">
            <table class="table">
                <thead>
                <tr>
                    <th scope="col">Sản phẩm</th>
                    <th scope="col">Tên</th>
                    <th scope="col">Giá bán</th>
                    <th scope="col">Số lượng</th>
                    <th scope="col">Thành tiền</th>
                    <th scope="col">Xử lý</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${ empty cartDetails}">
                    <tr>
                        <td colspan="6">
                            Không có sản phẩm trong giỏ hàng
                        </td>
                    </tr>
                </c:if>
                <c:forEach var="cartDetail" items="${cartDetails}" varStatus = "status">
                    <tr>
                        <th scope="row">
                            <div class="d-flex align-items-center">
                                <img src="/images/products/${cartDetail.product.image}"
                                     class="img-fluid me-5 rounded-circle"
                                     style="width: 80px; height: 80px;" alt="">
                            </div>
                        </th>
                        <td>
                            <p class="mb-0 mt-4">
                                <a href="/product/${cartDetail.product.id}" target="_blank">
                                        ${cartDetail.product.name}</a>
                            </p>
                        </td>
                        <td>
                            <p class="mb-0 mt-4">
                                <fmt:formatNumber value="${cartDetail.price}" type="number" />
                                VNĐ
                            </p>
                        </td>
                        <td>
                            <div class="input-group quantity mt-4" style="width: 100px;">
                                <div class="input-group-btn">
                                    <button
                                            class="btn btn-sm btn-minus rounded-circle bg-light border">
                                        <i class="fa fa-minus"></i>
                                    </button>
                                </div>
                                <input type="text"
                                       class="form-control form-control-sm text-center border-0"
                                       name="cartDetails[${status.index}].quantity"
                                       id="cartDetails${status.index}.quantity"
                                       value="${cartDetail.quantity}"
                                       data-cart-detail-id="${cartDetail.id}"
                                       data-cart-detail-price="${cartDetail.price}"
                                       data-cart-detail-index="${status.index}">
                                <div class="input-group-btn">
                                    <button
                                            class="btn btn-sm btn-plus rounded-circle bg-light border">
                                        <i class="fa fa-plus"></i>
                                    </button>
                                </div>
                            </div>
                        </td>
                        <td>
                            <p class="mb-0 mt-4" data-cart-detail-id="${cartDetail.id}">
                                <fmt:formatNumber
                                        value="${cartDetail.price*cartDetail.quantity}" /> VNĐ
                            </p>
                        </td>
                        <td>
                            <form method="post" action="/delete-cart-product/${cartDetail.id}">
                                <input type="hidden" name="${_csrf.parameterName}"
                                       value="${_csrf.token}" />

                                <button class="btn btn-md rounded-circle bg-light border mt-4">
                                    <i class="fa fa-times text-danger"></i>
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <!-- CSRF token để JS sử dụng trong AJAX -->
            <input type="hidden" id="csrfToken" name="${_csrf.parameterName}" value="${_csrf.token}" />
        </div>
        <c:if test="${not empty cartDetails}">
            <form:form method="get" action="/checkout">
                <button type="submit" class="btn btn-primary px-4 py-2 rounded-pill text-uppercase mt-4 float-end">
                    Thanh toán
                </button>
            </form:form>
        </c:if>
    </div>
</div>
<!-- Cart Page End -->


<!-- Footer Start -->
<jsp:include page="../layout/footer.jsp" />
<!-- Footer End -->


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