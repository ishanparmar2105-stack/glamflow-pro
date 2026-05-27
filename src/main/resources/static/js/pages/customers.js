async function render_customers(container) {
  document.getElementById('pageTitle').textContent = 'Customers';
  const customers = await api.get('/customers');
  
  container.innerHTML = `
    <div class="card">
      <h3>Customer Directory</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Name</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Tier</th>
          </tr>
        </thead>
        <tbody>
          ${customers.map(c => `
            <tr>
              <td>${c.name}</td>
              <td>${c.phone}</td>
              <td>${c.email}</td>
              <td>${c.tier}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}
