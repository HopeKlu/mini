document.addEventListener("DOMContentLoaded", function () {
    // Load cart when the page loads
    loadCart();

    // Add event listeners to all "Add to Cart" buttons
    const addToCartButtons = document.querySelectorAll(".add-to-cart");
    addToCartButtons.forEach(button => {
        button.addEventListener("click", function () {
            // Get product details from data attributes
            const productId = button.getAttribute("data-product-id");
            const productName = button.getAttribute("data-product-name");
            const productPrice = parseFloat(button.getAttribute("data-product-price"));

            // Call the addToCart function
            addToCart(productId, productName, productPrice);
        });
    });

    // Checkout button event listener
    const checkoutBtn = document.getElementById("checkout-btn");
    if (checkoutBtn) {
        checkoutBtn.addEventListener("click", function () {
            localStorage.removeItem("cart"); // Clear cart
            loadCart(); // Refresh cart display
            alert("Checkout successful! Your cart is now empty.");
        });
    }
});

// Function to add item to cart
function addToCart(productId, productName, productPrice, quantity = 1) {
    let cart = JSON.parse(localStorage.getItem("cart")) || [];

    // Check if the product is already in the cart
    const existingItem = cart.find(item => item.id === productId);

    if (existingItem) {
        // Update quantity if the item already exists
        existingItem.quantity += quantity;
    } else {
        // Add new item to the cart
        cart.push({
            id: productId,
            name: productName,
            price: productPrice,
            quantity: quantity
        });
    }

    // Save updated cart to localStorage
    localStorage.setItem("cart", JSON.stringify(cart));

    // Show a confirmation message
    alert(`${productName} has been added to your cart!`);

    // Update the cart display (if on the cart page)
    if (window.location.pathname.includes("cart.html")) {
        loadCart();
    }

    // Update the cart count in the header
    updateCartCount();
}

// Function to load and display the cart
function loadCart() {
    const cartItems = document.getElementById("cart-items");
    const emptyMessage = document.getElementById("empty-message");
    const totalAmount = document.getElementById("total-amount");

    if (cartItems && emptyMessage && totalAmount) {
        const cart = JSON.parse(localStorage.getItem("cart")) || [];
        cartItems.innerHTML = "";

        if (cart.length === 0) {
            emptyMessage.style.display = "block";
            totalAmount.textContent = "0.00";
        } else {
            emptyMessage.style.display = "none";
            let total = 0;

            cart.forEach(item => {
                const li = document.createElement("li");
                li.innerHTML = `
                    <span>${item.name} - $${item.price} x ${item.quantity}</span>
                    <button onclick="removeItem(${item.id})">Remove</button>
                `;
                cartItems.appendChild(li);

                // Calculate total price
                total += item.price * item.quantity;
            });

            // Update total price
            totalAmount.textContent = total.toFixed(2);
        }
    }
}

// Function to remove item from cart
function removeItem(productId) {
    let cart = JSON.parse(localStorage.getItem("cart")) || [];
    cart = cart.filter(item => item.id !== productId);
    localStorage.setItem("cart", JSON.stringify(cart));
    loadCart(); // Refresh cart display
}

// Function to update the cart count in the header
function updateCartCount() {
    const cart = JSON.parse(localStorage.getItem("cart")) || [];
    const cartCount = cart.reduce((total, item) => total + item.quantity, 0);
    const cartCountElement = document.getElementById("cart-count");

    if (cartCountElement) {
        cartCountElement.textContent = cartCount;
    }
}