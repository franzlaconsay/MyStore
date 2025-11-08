(() => {
    if (!hasToken()) {
        redirect('Login.html');
        return;
    }

    const renderProducts = (products) => {
        const container = document.getElementById('productContainer');
        container.innerHTML = '';
        products.forEach(p => {
            const card = document.createElement('div');
            card.className = 'col-sm-6 col-md-4 col-lg-3';
            card.innerHTML =
            `
                <div class="card h-100 shadow-sm">
                    <div class="ratio ratio-1x1">
                        <img src="${p.imageUrl || '/images/product.jpg'}" class="card-img-top object-fit-cover" alt="${p.name}">
                    </div>
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${p.name}</h5>
                        <p class="card-text text-muted small flex-grow-1">${p.description || p.name}</p>
                        <div class="d-flex justify-content-between align-items-center">
                            <span class="fw-bold text-primary">₱${p.price.toFixed(2)}</span>
                            <button class="btn btn-sm btn-outline-primary">Add to Cart</button>
                        </div>
                    </div>
                </div>
            `;
            card.querySelector('button').addEventListener('click', () => addToCart(p));
            container.appendChild(card);
        });
    };

    const fetchProducts = async () => {
        LoadingOverlay.show();
        try {
            const response = await fetch('/api/products', {
                headers: getAuthHeaders()
            });
            const products = await getResponseData(response);
            renderProducts(products);
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    const addToCart = async (product) => {
        LoadingOverlay.show();
        try {
            const response = await fetch('/api/cart/items', {
                method: 'POST',
                headers: getAuthHeaders(),
                body: JSON.stringify({
                    productId: product.id,
                    quantity: 1
                })
            });
            await getResponseData(response);
            alert(product.name + ' added to cart');
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    fetchProducts();
})();
