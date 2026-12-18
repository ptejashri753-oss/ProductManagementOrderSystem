
let credentials = {
    username: 'user',
    password: 'user123'
};

function auth() {
    return 'Basic ' + btoa(credentials.username + ':' + credentials.password);
}

function msg(message) {
    document.getElementById('message').textContent = message;
}

async function request(url, options = {}) {
    options.headers = {
        ...(options.headers || {}),
        'Content-Type': 'application/json',
        'Authorization': auth()
    };

    let response = await fetch(url, options);
    let data = await response.json().catch(() => ({}));

    if (!response.ok) {
        throw new Error(data.error || data.message || 'Request failed: ' + response.status);
    }

    return data;
}

// LOGIN
async function saveLogin() {
    let username = document.getElementById('username').value.trim();
    let password = document.getElementById('password').value;

    if (!username || !password) {
        msg('Please enter username and password.');
        return;
    }

    credentials = { username, password };

    try {
        await request('/api/products');

        document.getElementById('loginSection').style.display = 'none';
        document.getElementById('userSection').style.display = 'block';
        document.getElementById('welcomeMessage').textContent = 'Welcome, ' + username + '!';

        msg('Login successful!');

        document.getElementById('orders').innerHTML =
            'Click View My Orders to see your previous orders.';

        await loadCart();

    } catch (error) {
        credentials = { username: '', password: '' };
        msg('Login failed. Please check your username and password.');
    }
}

// LOGOUT
function logout() {
    credentials = { username: '', password: '' };

    document.getElementById('loginSection').style.display = 'block';
    document.getElementById('userSection').style.display = 'none';

    document.getElementById('username').value = '';
    document.getElementById('password').value = '';

    document.getElementById('cart').innerHTML =
        'Please sign in to view your cart.';

    document.getElementById('orders').innerHTML =
        'Please sign in to view your orders.';

    document.getElementById('ordersButton').textContent = 'View My Orders';

    msg('You have logged out successfully.');
}

// DISPLAY PRODUCTS
async function loadProducts() {
    try {
        let products = await request('/api/products');

        document.getElementById('products').innerHTML =
            products.length
                ? products.map(p => `
                    <article class="product">
                        <h3>${p.name}</h3>
                        <p>${p.description || ''}</p>
                        <p class="price">₹ ${p.price}</p>
                        <button onclick="addCart(${p.id})">Add to cart</button>
                    </article>
                `).join('')
                : 'No products available.';

    } catch (error) {
        msg(error.message);
    }
}

// ADD TO CART
async function addCart(id) {
    if (!credentials.username || !credentials.password) {
        msg('Please sign in before adding products.');
        return;
    }

    try {
        await request('/api/cart', {
            method: 'POST',
            body: JSON.stringify({
                productId: id,
                quantity: 1
            })
        });

        msg('Product added successfully!');
        await loadCart();

    } catch (error) {
        msg(error.message);
    }
}

// DISPLAY CART
async function loadCart() {
    if (!credentials.username || !credentials.password) {
        document.getElementById('cart').innerHTML =
            'Please sign in to view your cart.';
        return;
    }

    try {
        let items = await request('/api/cart');

        document.getElementById('cart').innerHTML =
            items.length
                ? items.map(item => `
                    <p>
                        ${item.product.name} × ${item.quantity}
                        <button onclick="removeItem(${item.id})">Remove</button>
                    </p>
                `).join('')
                : 'Your cart is empty.';

    } catch (error) {
        document.getElementById('cart').textContent = error.message;
    }
}

// REMOVE FROM CART
async function removeItem(id) {
    try {
        await request('/api/cart/' + id, {
            method: 'DELETE'
        });

        await loadCart();
        msg('Product removed successfully.');

    } catch (error) {
        msg(error.message);
    }
}

// CHECKOUT
async function checkout() {
    if (!credentials.username || !credentials.password) {
        msg('Please sign in before placing an order.');
        return;
    }

    try {
        let order = await request('/api/checkout', {
            method: 'POST'
        });

        msg('Order #' + order.id +
            ' placed successfully. Total: ₹' + order.total);

        await loadCart();

    } catch (error) {
        msg(error.message);
    }
}

// ORDER HISTORY - ONLY WHEN BUTTON IS CLICKED
async function loadOrders() {
    let ordersDiv = document.getElementById('orders');
    let ordersButton = document.getElementById('ordersButton');

    if (!credentials.username || !credentials.password) {
        ordersDiv.innerHTML = 'Please sign in to view your orders.';
        return;
    }

    ordersButton.textContent = 'Loading Orders...';

    try {
        let orders = await request('/api/orders');

        if (orders.length === 0) {
            ordersDiv.innerHTML = 'No previous orders found.';
        } else {
            ordersDiv.innerHTML = orders.map(order => `
                <article class="product">
                    <h3>Order #${order.id}</h3>
                    <p><strong>Customer:</strong> ${order.username}</p>
                    <p><strong>Total Amount:</strong> ₹${order.total}</p>
                    <p><strong>Status:</strong> ${order.status}</p>
                    <p><strong>Order Date:</strong>
                        ${order.createdAt
                            ? new Date(order.createdAt).toLocaleString()
                            : 'Not available'}
                    </p>
                </article>
            `).join('');
        }

        ordersButton.textContent = 'Refresh Order History';

    } catch (error) {
        ordersDiv.textContent = error.message;
        ordersButton.textContent = 'Try Again';
    }
}

// INITIAL LOAD
loadProducts();
loadCart();
