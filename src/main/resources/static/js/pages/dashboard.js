async function render_dashboard(container) {
  document.getElementById('pageTitle').textContent = 'Dashboard';

  const [appointments, customers, inventory] = await Promise.all([
    api.get('/appointments'),
    api.get('/customers'),
    api.get('/inventory')
  ]);
  
  const today = getTodayStr();
  const todayAppts = appointments.filter(a => a.startTime.startsWith(today));
  const lowStock = inventory.filter(i => i.quantity <= i.reorderLevel);

  container.innerHTML = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <h3>Appointments Today</h3>
        <div class="value">${todayAppts.length}</div>
      </div>
      <div class="kpi-card">
        <h3>Total Customers</h3>
        <div class="value">${customers.length}</div>
      </div>
      <div class="kpi-card">
        <h3>Low Stock Items</h3>
        <div class="value">${lowStock.length}</div>
      </div>
    </div>

    <div class="card">
      <h3>Today's Appointments</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Time</th>
            <th>Customer</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${todayAppts.map(a => {
            const time = new Date(a.startTime).toLocaleTimeString([], {hour: '2-digit', minute:'2-digit'});
            return `
              <tr>
                <td>${time}</td>
                <td>${a.customer ? a.customer.name : 'Unknown'}</td>
                <td>${a.status}</td>
              </tr>
            `;
          }).join('')}
          ${todayAppts.length === 0 ? '<tr><td colspan="3">No appointments today</td></tr>' : ''}
        </tbody>
      </table>
    </div>

    ${lowStock.length > 0 ? `
      <div class="card" style="border-left: 5px solid red;">
        <h3>Low Stock Alert</h3>
        <ul>
          ${lowStock.map(i => `<li>${i.name} - Only ${i.quantity} left</li>`).join('')}
        </ul>
      </div>
    ` : ''}
  `;
}
