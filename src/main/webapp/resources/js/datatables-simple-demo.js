window.addEventListener('DOMContentLoaded', event => {
    // Simple-DataTables
    // https://github.com/fiduswriter/Simple-DataTables/wiki

    const datatablesSimple = document.getElementById('datatablesSimple');
    if (datatablesSimple) {
        new simpleDatatables.DataTable(datatablesSimple, {
            perPageSelect: [5, 10, 15, 20],
            searchable: false,
            labels: {
                info: "", // Ẩn thông tin "Showing 1 to 5 of 5 entries"
                next: ">", // Tùy chỉnh nút "Next"
                prev: "<", // Tùy chỉnh nút "Previous"
                perPage: "Số lượng đơn hàng"
            },
            paging: true, // Bật phân trang
            perPage: 10 // 10 bản ghi mỗi trang
        });
    }
});