(function ($) {
  "use strict";

  // Spinner
  var spinner = function () {
    setTimeout(function () {
      if ($("#spinner").length > 0) {
        $("#spinner").removeClass("show");
      }
    }, 1);
  };
  spinner(0);

  // Fixed Navbar
  $(window).scroll(function () {
    if ($(window).width() < 992) {
      if ($(this).scrollTop() > 55) {
        $(".fixed-top").addClass("shadow");
      } else {
        $(".fixed-top").removeClass("shadow");
      }
    } else {
      if ($(this).scrollTop() > 55) {
        $(".fixed-top").addClass("shadow").css("top", 0);
      } else {
        $(".fixed-top").removeClass("shadow").css("top", 0);
      }
    }
  });

  // Back to top button
  $(window).scroll(function () {
    if ($(this).scrollTop() > 300) {
      $(".back-to-top").fadeIn("slow");
    } else {
      $(".back-to-top").fadeOut("slow");
    }
  });
  $(".back-to-top").click(function () {
    $("html, body").animate({ scrollTop: 0 }, 1500, "easeInOutExpo");
    return false;
  });

  // Testimonial carousel
  $(".testimonial-carousel").owlCarousel({
    autoplay: true,
    smartSpeed: 2000,
    center: false,
    dots: true,
    loop: true,
    margin: 25,
    nav: true,
    navText: [
      '<i class="bi bi-arrow-left"></i>',
      '<i class="bi bi-arrow-right"></i>',
    ],
    responsiveClass: true,
    responsive: {
      0: {
        items: 1,
      },
      576: {
        items: 1,
      },
      768: {
        items: 1,
      },
      992: {
        items: 2,
      },
      1200: {
        items: 2,
      },
    },
  });

  // vegetable carousel
  $(".vegetable-carousel").owlCarousel({
    autoplay: true,
    smartSpeed: 1500,
    center: false,
    dots: true,
    loop: true,
    margin: 25,
    nav: true,
    navText: [
      '<i class="bi bi-arrow-left"></i>',
      '<i class="bi bi-arrow-right"></i>',
    ],
    responsiveClass: true,
    responsive: {
      0: {
        items: 1,
      },
      576: {
        items: 1,
      },
      768: {
        items: 2,
      },
      992: {
        items: 3,
      },
      1200: {
        items: 4,
      },
    },
  });

  // Modal Video
  $(document).ready(function () {
    var $videoSrc;
    $(".btn-play").click(function () {
      $videoSrc = $(this).data("src");
    });
    console.log($videoSrc);

    $("#videoModal").on("shown.bs.modal", function (e) {
      $("#video").attr(
        "src",
        $videoSrc + "?autoplay=1&amp;modestbranding=1&amp;showinfo=0"
      );
    });

    $("#videoModal").on("hide.bs.modal", function (e) {
      $("#video").attr("src", $videoSrc);
    });
  });

  $(".quantity button").on("click", function () {
    let change = 0;
    const button = $(this);
    const input = button.closest(".quantity").find("input");
    let oldValue = parseInt(input.val()) || 1;
    let newVal = oldValue;

    if (button.hasClass("btn-plus")) {
      newVal = oldValue + 1;
      change = 1;
    } else if (oldValue > 1) {
      newVal = oldValue - 1;
      change = -1;
    }

    input.val(newVal);

    // Cập nhật tổng số sản phẩm trong giỏ
    let totalItems = 0;
    $("input[data-cart-detail-index]").each(function () {
      totalItems += parseInt($(this).val()) || 0;
    });
    $("#sumCart").text(totalItems);

    // Cập nhật form ẩn
    const index = input.attr("data-cart-detail-index");
    const formInput = document.getElementById(`cartDetails${index}.quantity`);
    if (formInput) {
      $(formInput).val(newVal);
    }

    // Cập nhật giá tiền riêng sản phẩm
    const price = parseFloat(input.attr("data-cart-detail-price")) || 0;
    const id = input.attr("data-cart-detail-id");
    const itemTotal = price * newVal;
    $(`p[data-cart-detail-id='${id}']`).text(
      formatCurrency(itemTotal.toFixed(2)) + " đ"
    );

    // Cập nhật tổng tiền giỏ hàng
    const totalPriceElement = $(`p[data-cart-total-price]`);
    if (totalPriceElement.length) {
      const currentTotal =
        parseFloat(totalPriceElement.first().attr("data-cart-total-price")) ||
        0;
      const newTotal = currentTotal + change * price;

      totalPriceElement.each(function () {
        $(this).text(formatCurrency(newTotal.toFixed(2)) + " đ");
        $(this).attr("data-cart-total-price", newTotal);
      });
    }

    // Gửi request cập nhật số lượng lên server
    const productId = input.attr("data-cart-detail-id");
    if (productId) {
      const token = $("meta[name='_csrf']").attr("content");
      const header = $("meta[name='_csrf_header']").attr("content");

      $.ajax({
        url: "/cart/update",
        type: "POST",
        data: {
          productId: productId,
          quantity: newVal,
        },
        beforeSend: function (xhr) {
          xhr.setRequestHeader(header, token);
        },
        success: function (response) {
          if (response !== "success") {
            console.error("Failed to update cart quantity");
          }
        },
        error: function (xhr, status, error) {
          console.error("Error updating cart quantity:", error);
        },
      });
    }
  });

  function formatCurrency(value) {
    // Use the 'vi-VN' locale to format the number according to Vietnamese currency format
    // and 'VND' as the currency type for Vietnamese đồng
    const formatter = new Intl.NumberFormat("vi-VN", {
      style: "decimal",
      minimumFractionDigits: 0, // No decimal part for whole numbers
    });

    let formatted = formatter.format(value);
    // Replace dots with commas for thousands separator
    formatted = formatted.replace(/\./g, ",");
    return formatted;
  }

  //add active class to header
  const navElement = $("#navbarCollapse");
  const currentUrl = window.location.pathname;
  navElement.find("a.nav-link").each(function () {
    const link = $(this); // Get the current link in the loop
    const href = link.attr("href"); // Get the href attribute of the link

    if (href === currentUrl) {
      link.addClass("active"); // Add 'active' class if the href matches the current URL
    } else {
      link.removeClass("active"); // Remove 'active' class if the href does not match
    }
  });
  $(document).ready(function () {
    // Initialize checkboxes based on URL parameters when page loads
    initializeFilters();

    // Filter button click handler
    $("#btnFilter").click(function (event) {
      event.preventDefault();

      let url = "/products?page=1"; // Reset to page 1 when filtering
      const sort = document.getElementById("sortPrice").value;

      // Collect checked categories and append to URL
      $("#categoryFilter .form-check-input:checked").each(function () {
        url += "&category=" + $(this).val();
      });

      $("#brandFilter .form-check-input:checked").each(function () {
        url += "&brand=" + $(this).val();
      });

      if (sort) {
        url += "&sort=" + sort;
      }

      // Navigate to the filtered URL
      window.location.href = url;
    });
  });

  // Function to initialize filter checkboxes based on URL parameters
  function initializeFilters() {
    const params = new URLSearchParams(window.location.search);

    // Check category checkboxes based on URL parameters
    const categoryParams = params.getAll("category");
    const brandParams = params.getAll("brand");
    if (categoryParams.length > 0) {
      categoryParams.forEach((categoryId) => {
        $(`#categoryFilter .form-check-input[value="${categoryId}"]`).prop(
          "checked",
          true
        );
      });
    }
    if (brandParams.length > 0) {
      brandParams.forEach((brandId) => {
        $(`#brandFilter .form-check-input[value="${brandId}"]`).prop(
          "checked",
          true
        );
      });
    }
  }

  //handle add to cart with ajax
  // $('.btnAddToCartHomepage').click(function (event) {
  //     event.preventDefault();
  //
  //     if (!isLogin()) {
  //         $.toast({
  //             heading: 'Lỗi thao tác',
  //             text: 'Bạn cần đăng nhập tài khoản',
  //             position: 'top-right',
  //             icon: 'error'
  //         })
  //         return;
  //     }
  //
  //     const productId = $(this).attr('data-product-id');
  //     const token = $("meta[name='_csrf']").attr("content");
  //     const header = $("meta[name='_csrf_header']").attr("content");
  //
  //     $.ajax({
  //         url: `${window.location.origin}/api/add-product-to-cart`,
  //         beforeSend: function (xhr) {
  //             xhr.setRequestHeader(header, token);
  //         },
  //         type: "POST",
  //         data: JSON.stringify({ quantity: 1, productId: productId }),
  //         contentType: "application/json",
  //
  //         success: function (response) {
  //             const sum = +response;
  //             //update cart
  //             $("#sumCart").text(sum)
  //             //show message
  //             $.toast({
  //                 heading: 'Giỏ hàng',
  //                 text: 'Thêm sản phẩm vào giỏ hàng thành công',
  //                 position: 'top-right',
  //
  //             })
  //
  //         },
  //         error: function (response) {
  //             alert("có lỗi xảy ra, check code đi ba :v")
  //             console.log("error: ", response);
  //         }
  //
  //     });
  // });
  //
  //
  //
  // $('.btnAddToCartDetail').click(function (event) {
  //     event.preventDefault();
  //     if (!isLogin()) {
  //         $.toast({
  //             heading: 'Lỗi thao tác',
  //             text: 'Bạn cần đăng nhập tài khoản',
  //             position: 'top-right',
  //             icon: 'error'
  //         })
  //         return;
  //     }
  //
  //     const productId = $(this).attr('data-product-id');
  //     const token = $("meta[name='_csrf']").attr("content");
  //     const header = $("meta[name='_csrf_header']").attr("content");
  //     const quantity = $("#cartDetails0\\.quantity").val();
  //     $.ajax({
  //         url: `${window.location.origin}/api/add-product-to-cart`,
  //         beforeSend: function (xhr) {
  //             xhr.setRequestHeader(header, token);
  //         },
  //         type: "POST",
  //         data: JSON.stringify({ quantity: quantity, productId: productId }),
  //         contentType: "application/json",
  //
  //         success: function (response) {
  //             const sum = +response;
  //             //update cart
  //             $("#sumCart").text(sum)
  //             //show message
  //             $.toast({
  //                 heading: 'Giỏ hàng',
  //                 text: 'Thêm sản phẩm vào giỏ hàng thành công',
  //                 position: 'top-right',
  //
  //             })
  //
  //         },
  //         error: function (response) {
  //             alert("có lỗi xảy ra, check code đi ba :v")
  //             console.log("error: ", response);
  //         }
  //
  //     });
  // });

  $(".btnAddToCartHomepage, .btnAddToCartDetail").click(function (event) {
    event.preventDefault();

    if (!isLogin()) {
      $.toast({
        heading: "Lỗi thao tác",
        text: "Bạn cần đăng nhập tài khoản",
        position: "top-right",
        icon: "error",
      });
      return;
    }

    const productId = $(this).attr("data-product-id");
    const quantity = $(this).hasClass("btnAddToCartDetail")
      ? $("#cartDetails0\\.quantity").val()
      : 1;
    const token = $("meta[name='_csrf']").attr("content");
    const header = $("meta[name='_csrf_header']").attr("content");

    $.ajax({
      url: `${window.location.origin}/api/add-product-to-cart`,
      type: "POST",
      data: JSON.stringify({ quantity: quantity, productId: productId }),
      contentType: "application/json",
      beforeSend: function (xhr) {
        xhr.setRequestHeader(header, token);
      },
      success: function (response) {
        const sum = +response;
        $("#sumCart").text(sum);
        $.toast({
          heading: "Giỏ hàng",
          text: "Thêm sản phẩm vào giỏ hàng thành công",
          position: "top-right",
        });
      },
      error: function (response) {
        console.log("AJAX error:", response);
        alert("Có lỗi xảy ra, kiểm tra console để debug!");
      },
    });
  });

  function isLogin() {
    const navElement = $("#navbarCollapse");
    const childLogin = navElement.find("a.a-login");
    if (childLogin.length > 0) {
      return false;
    }
    return true;
  }
})(jQuery);
