function loadProducts() {
    fetch("http://localhost:8080/products")
        .then(r => r.json())
        .then(data => {
            let div = document.getElementById("product-list");
            div.innerHTML = "";
            data.forEach(p => {
                div.innerHTML += `<p>${p.name} - ₹${p.price}</p>`;
            });
        })
        .catch(() => alert("FAILED"));
}

function addProduct() {
    fetch("http://localhost:8080/products", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            name: document.getElementById("name").value,
            price: document.getElementById("price").value
        })
    }).then(() => loadProducts());
}
