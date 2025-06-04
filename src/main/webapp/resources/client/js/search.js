$(document).ready(function() {
    const searchBox = $('#searchBox');
    const searchResults = $('#searchResults');
    let typingTimer;
    const doneTypingInterval = 10; // wait 500ms after user stops typing

    // Hide search results initially
    searchResults.hide();

    // Handle keyup event on search box
    searchBox.on('keyup', function() {
        clearTimeout(typingTimer);
        if (searchBox.val()) {
            typingTimer = setTimeout(performSearch, doneTypingInterval);
        } else {
            searchResults.hide();
        }
    });

    // Handle click outside to close results
    $(document).on('click', function(event) {
        if (!$(event.target).closest('#searchBox, #searchResults').length) {
            searchResults.hide();
        }
    });

    // Handle search functionality
    function performSearch() {
        const query = searchBox.val().trim();
        if (query.length < 2) {
            searchResults.hide();
            return;
        }

        // AJAX call to fetch search results
        $.ajax({
            url: '/api/products/search',
            method: 'GET',
            data: { name: query },
            success: function(data) {
                displayResults(data);
            },
            error: function(xhr) {
                console.error('Search failed:', xhr);
            }
        });
    }

    // Display search results
    function displayResults(products) {
        if (products.length === 0) {
            searchResults.html('<div class="no-results">Không tìm thấy sản phẩm</div>');
        } else {
            let resultsHtml = '<div class="search-results-container">';

            products.forEach(product => {
                resultsHtml += `
                    <div class="search-result-item">
                        <a href="/products/${product.id}" class="product-result">
                            <div class="product-image">
                                <img src="/images/products/${product.image || 'default.jpg'}" alt="${product.name}">
                            </div>
                            <div class="product-info">
                                <div class="product-title">${product.name}</div>
                            </div>
                        </a>
                    </div>
                `;
            });

            resultsHtml += '</div>';
            searchResults.html(resultsHtml);
        }

        searchResults.show();
    }
});