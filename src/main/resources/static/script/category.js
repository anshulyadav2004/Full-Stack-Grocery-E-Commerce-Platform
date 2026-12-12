const editCategoryForm = document.getElementById("editCategoryForm");

editCategoryForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const formData = new FormData(editCategoryForm);

    try {
        const response = await fetch(editCategoryForm.action, {
            method: "POST",
            body: new URLSearchParams(formData)
        });

        const result = await response.json();

        if (response.ok && result.success) {

            // Updated category details
            const category = result.category;

            // Find the row using category ID
            const row = document.querySelector(
                `tr[data-category-id="${category.id}"]`
            );

            if (row) {
                row.querySelector(".categoryName").textContent = category.name;
            }

            closeModal("editCategoryModal");

            alert(result.message);

        } else {
            alert("Category could not be updated");
        }

    } catch (error) {
        console.error("Error:", error);
    }

});


document.querySelectorAll(".deleteCategoryForm").forEach(form => {

    form.addEventListener("submit", async function(event) {

        event.preventDefault();

        const confirmDelete = confirm(
            "Are you sure you want to delete this category?"
        );

        if (!confirmDelete) return;

        try {

            const formData = new FormData(form);

            const response = await fetch(form.action, {
                method: "POST",
                body: new URLSearchParams(formData)
            });

            const result = await response.json();

            if (response.ok && result.success) {

                form.closest("tr").remove();
                alert(result.message);

            } else {
                alert("Category could not be deleted");
            }

        } catch (error) {
            console.error("Delete Error:", error);
        }

    });

});


const addCategoryForm = document.getElementById("addCategoryForm");

if (addCategoryForm) {

    addCategoryForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const formData = new FormData(addCategoryForm);

        try {

            const response = await fetch(addCategoryForm.action, {
                method: "POST",
                body: new URLSearchParams(formData)
            });

            const result = await response.json();

            console.log(result);

            if (response.ok && result.success) {

                const category = result.category;

                const tableBody = document.getElementById("categoryTableBody");

                // Remove empty message
                const emptyRow = document.getElementById("emptyCategoryRow");

                if (emptyRow) {
                    emptyRow.remove();
                }

                // Create new row
                const newRow = document.createElement("tr");

                // Category name
                const nameCell = document.createElement("td");
                nameCell.className = "p-3 font-medium text-slate-700";
                nameCell.textContent = category.name;

                // Actions
                const actionCell = document.createElement("td");
                actionCell.className = "p-3 text-right";
                actionCell.textContent = "—";

                newRow.appendChild(nameCell);
                newRow.appendChild(actionCell);

                tableBody.appendChild(newRow);

                // Clear input
                addCategoryForm.reset();

            } else {
                console.error("Category could not be added:", result);
            }

        } catch (error) {
            console.error("Error:", error);
        }

    });

}

// Open Manage Categories Modal
function openManageCategoriesModal() {

    document.getElementById('manageCategoriesModal')
        .classList.remove('hidden');

}



// Open Edit Category Modal
function openEditCategoryModal(button) {

    const categoryId = button.getAttribute('data-id');
    const categoryName = button.getAttribute('data-name');

    document.getElementById('editCategoryId').value = categoryId;

    document.getElementById('editCategoryName').value = categoryName;

    document.getElementById('editCategoryModal')
        .classList.remove('hidden');

}


function closeModal(id) {
    document.getElementById(id).classList.add('hidden');
}

let salesChart = null;
function initAnalyticsChart() {
    if (salesChart) return;
    const canvas = document.getElementById('categorySalesChart');
    if (!canvas) return;
    salesChart = new Chart(canvas.getContext('2d'), {
        type: 'doughnut',
        data: {
            labels: ['Atta & Grains', 'Oils & Spices', 'Dairy & Fresh', 'Snacks & Tea', 'Household'],
            datasets: [{
                data: [40, 25, 18, 12, 5],
                backgroundColor: ['#16a34a', '#d97706', '#3b82f6', '#a855f7', '#f43f5e']
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: { legend: { position: 'right' } }
        }
    });
}
