(() => {
    if (!hasToken()) {
        redirect('Login.html');
        return;
    }

    const checkoutBtn = document.getElementById('checkout');

    const renderCart = (cart) => {
        const container = document.getElementById('cartContainer');
        const cartTotal = document.getElementById('cartTotal');
        container.innerHTML = '';
        cart.items.forEach(item => {
            const card = document.createElement('div');
            card.className = 'col-md-4';
            card.innerHTML =
            `
                <div class="card shadow-sm">
                    <div class="card-body">
                    <h5 class="card-title">${item.productName}</h5>
                    <p class="card-text mb-1">₱${item.price.toFixed(2)}</p>
                    <p class="card-text">Qty: ${item.quantity}</p>
                    <button class="btn btn-danger btn-sm">Remove</button>
                    </div>
                </div>
            `;
            card.querySelector('button').addEventListener('click', () => removeItem(item));
            container.appendChild(card);
        });
        cartTotal.textContent = `Total: ₱${cart.totalPrice.toFixed(2)}`;
    };

    const fetchCart = async () => {
        LoadingOverlay.show();
        try {
            const response = await fetch('/api/cart', {
                headers: getAuthHeaders()
            });
            const cart = await getResponseData(response);
            renderCart(cart);
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    const removeItem = async (item) => {
        LoadingOverlay.show();
        try {
            const response = await fetch(`/api/cart/items/${item.productId}`, {
                method: 'DELETE',
                headers: getAuthHeaders()
            });
            const cart = await getResponseData(response);
            renderCart(cart);
            alert(item.productName + ' removed from cart');
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    checkoutBtn.addEventListener('click', async () => {
        if (!confirm('Are you sure to place this order?')) {
            return;
        }
        LoadingOverlay.show();
        try {
            const response = await fetch(`/api/orders`, {
                method: 'POST',
                headers: getAuthHeaders()
            });
            await getResponseData(response);
            alert('Order placed successfully');
            redirect('Orders.html');
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    });

    fetchCart();
})();
