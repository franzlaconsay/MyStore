(() => {
    if (!hasToken()) {
        redirect('Login.html');
        return;
    }

    const renderOrders = (orders) => {
        const container = document.getElementById('ordersContainer');
        container.innerHTML = '';
        orders.forEach(order => {
            const card = document.createElement('div');
            card.className = 'col-12';
            card.innerHTML =
            `
                <div class="card shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center mb-2">
                            <h5 class="card-title mb-0">Order ID: ${order.id}</h5>
                            <span class="badge bg-primary">${order.status}</span>
                        </div>
                        <p class="card-text mb-1"><strong>Date:</strong> ${order.orderDate}</p>
                        <p class="card-text mb-1"><strong>Total:</strong> ₱${order.totalPrice.toFixed(2)}</p>
                        <p class="card-text"><strong>Items:</strong> ${order.items.map(item => `${item.productName} × ${item.quantity}`).join(', ')}</p>
                    </div>
                </div>
            `;
            container.appendChild(card);
        });
    };

    const fetchOrders = async () => {
        LoadingOverlay.show();
        try {
            const response = await fetch('/api/orders', {
                headers: getAuthHeaders()
            });
            const orders = await getResponseData(response);
            renderOrders(orders);
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    fetchOrders();
})();
