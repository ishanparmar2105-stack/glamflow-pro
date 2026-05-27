async function render_inventory(container) {
  document.getElementById('pageTitle').textContent = 'Inventory';
  const inventory = await api.get('/inventory');
  
  container.innerHTML = `
    <div class="card">
      <h3>Inventory Items</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>SKU</th>
            <th>Name</th>
            <th>Category</th>
            <th>Quantity</th>
            <th>Reorder Level</th>
          </tr>
        </thead>
        <tbody>
          ${inventory.map(i => `
            <tr style="${i.quantity <= i.reorderLevel ? 'background-color: #ffcccc;' : ''}">
              <td>${i.sku}</td>
              <td>${i.name}</td>
              <td>${i.category}</td>
              <td>${i.quantity}</td>
              <td>${i.reorderLevel}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}
