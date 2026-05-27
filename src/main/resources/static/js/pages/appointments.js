async function render_appointments(container) {
  document.getElementById('pageTitle').textContent = 'Appointments';
  const appointments = await api.get('/appointments');
  
  container.innerHTML = `
    <div class="card">
      <div style="display:flex; justify-content:space-between; margin-bottom:15px;">
        <h3>All Appointments</h3>
        <button class="btn btn-success" onclick="openNewAppointmentModal()">+ New Appointment</button>
      </div>
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Date & Time</th>
            <th>Customer</th>
            <th>Service</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${appointments.map(a => `
            <tr>
              <td>#${a.id}</td>
              <td>${new Date(a.startTime).toLocaleString()}</td>
              <td>${a.customer ? a.customer.name : 'N/A'}</td>
              <td>${a.service ? a.service.name : 'N/A'}</td>
              <td>${a.status}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}

