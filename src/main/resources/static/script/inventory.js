document.getElementById("inventoryTableBody")
    .addEventListener("submit", async function(event) {

        const form = event.target;

        if (!form.classList.contains("delete-product-form")) {
            return;
        }

        event.preventDefault();

        if (!confirm("Are you sure you want to delete this product?")) {
            return;
        }

        const formData = new FormData(form);

        try {
            const response = await fetch(form.action, {
                method: "POST",
                body: new URLSearchParams(formData)
            });

            const result = await response.json();

            if (response.ok && result.success) {
                alert(result.message);

                const row = form.closest("tr");
                row.remove();

            } else {
                alert(result.message || "Product deletion failed");
            }

        } catch (error) {
            console.error(error);
            alert("Something went wrong!");
        }
    });

document.getElementById("inventoryTableBody")
    .addEventListener("submit", async function(event) {

        const form = event.target;

        if (!form.classList.contains("update-stock-form")) {
            return;
        }

        event.preventDefault();

        const formData = new FormData(form);

        try {

            const response = await fetch(form.action, {
                method: "POST",
                body: new URLSearchParams(formData)
            });

            const result = await response.json();

            if (response.ok && result.success) {

                alert(result.message);

                // Updated stock status
                const row = form.closest("tr");
                const stock = Number(form.querySelector('[name="stockQty"]').value);

                const statusCell = row.querySelector(".stock-status");

                if (stock <= 5) {
                    statusCell.innerHTML = `
                    <span class="bg-rose-100 text-rose-800 text-[10px] font-extrabold px-2 py-0.5 rounded-full">
                        Low (${stock})
                    </span>`;
                } else {
                    statusCell.innerHTML = `
                    <span class="bg-emerald-100 text-emerald-800 text-[10px] font-extrabold px-2 py-0.5 rounded-full">
                        Sufficient
                    </span>`;
                }

            } else {
                alert(result.message || "Stock update failed");
            }

        } catch (error) {

            console.error(error);
            alert("Something went wrong!");

        }

    });

function openAddProductModal() {
    document.getElementById('addProductModal').classList.remove('hidden');
}

const addProductForm = document.getElementById("addProductForm");

addProductForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const formData = new FormData(addProductForm);

    try {

        const response = await fetch(addProductForm.action, {
            method: "POST",
            body: new URLSearchParams(formData)
        });

        const result = await response.json();

        if (result.success) {



            const product = result.product;

            const tbody = document.getElementById("inventoryTableBody");

            // Remove empty message
            const emptyMessage = document.getElementById("emptyInventoryMessage");

            if (emptyMessage) {
                emptyMessage.remove();
            }

            // Create new row
            const row = document.createElement("tr");

            row.innerHTML = `
        <td class="py-3 px-3">
            <span class="font-bold text-slate-900 block"></span>
            <span class="text-[10px] text-slate-400 uppercase tracking-wide font-semibold"></span>
        </td>

        <td class="py-3 px-3 text-slate-600"></td>

        <td class="py-3 px-3 line-through text-slate-400"></td>

        <td class="py-3 px-3 font-bold text-emerald-700"></td>

        <td class="py-3 px-3"></td>

        <td class="py-3 px-3"></td>

        <td class="py-3 px-3 text-right">New</td>
    `;

            const cells = row.children;

            cells[0].children[0].textContent = product.name;
            cells[0].children[1].textContent = product.categoryName;

            cells[1].textContent = product.weight;
            cells[2].textContent = "₹ " + product.originalPrice;
            cells[3].textContent = "₹ " + product.price;
            cells[4].textContent = product.stock;

            cells[5].textContent = product.stock <= 5
                ? "Low (" + product.stock + ")"
                : "Sufficient";

            tbody.prepend(row);

            alert(result.message);

            addProductForm.reset();

            closeModal('addProductModal');


        } else {
            alert("Product could not be added.");
        }

    } catch (error) {
        console.error("Error:", error);
        alert("Something went wrong!");
    }

});