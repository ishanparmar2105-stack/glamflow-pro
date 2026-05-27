async function render_services(container) {
  document.getElementById('pageTitle').textContent = 'Services';
  const services = await api.get('/services');
  
  container.innerHTML = `
    <div class="card">
      <h3>Service Catalog</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Category</th>
            <th>Name</th>
            <th>Duration (min)</th>
            <th>Price</th>
          </tr>
        </thead>
        <tbody>
          ${services.map(s => `
            <tr>
              <td>${s.category}</td>
              <td>${s.name}</td>
              <td>${s.durationMinutes}</td>
              <td>₹${s.price}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}
