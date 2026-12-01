
let cart = [];

function addToCart(name, price) {
    let existingItem = cart.find(item => item.name === name);

    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    displayCart();
}

function changeQuantity(name, change) {
    let item = cart.find(item => item.name === name);

    if (!item) return;

    item.quantity += change;

    if (item.quantity <= 0) {
        cart = cart.filter(item => item.name !== name);
    }

    displayCart();
}

function displayCart() {
    let cartList = document.getElementById("cart-items");
    let total = 0;

    cartList.innerHTML = "";

    if (cart.length === 0) {
        cartList.innerHTML = "<li>Your cart is empty.</li>";
    }

    cart.forEach(item => {
        let subtotal = item.price * item.quantity;
        total += subtotal;

        let li = document.createElement("li");

        li.innerHTML = `
            ${item.name} - ₹${item.price}
            × ${item.quantity}
            <button class="small" onclick="changeQuantity('${item.name}', 1)">+</button>
            <button class="small" onclick="changeQuantity('${item.name}', -1)">−</button>
            = ₹${subtotal}
        `;

        cartList.appendChild(li);
    });

    document.getElementById("total").textContent = total;
}

function generateBill() {
    if (cart.length === 0) {
        alert("Please add food items first!");
        return;
    }

    let total = 0;

    let bill = `
        <h2>Restaurant Bill</h2>
        <table border="1" cellpadding="10">
            <tr>
                <th>Food</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
            </tr>
    `;

    cart.forEach(item => {
        let subtotal = item.price * item.quantity;
        total += subtotal;

        bill += `
            <tr>
                <td>${item.name}</td>
                <td>₹${item.price}</td>
                <td>${item.quantity}</td>
                <td>₹${subtotal}</td>
            </tr>
        `;
    });

    bill += `
        </table>
        <h3>Grand Total: ₹${total}</h3>
        <button onclick="window.print()">Print Bill</button>
    `;

    let billWindow = window.open("", "_blank");

    if (!billWindow) {
        alert("Please allow pop-ups to generate the bill.");
        return;
    }

    billWindow.document.write(`
        <!DOCTYPE html>
        <html>
        <head><title>Restaurant Bill</title></head>
        <body>${bill}</body>
        </html>
    `);

    billWindow.document.close();
}
