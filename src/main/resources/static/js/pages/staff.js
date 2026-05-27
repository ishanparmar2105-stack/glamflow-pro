async function render_staff(container) {
  document.getElementById('pageTitle').textContent = 'Staff Members';
  const staff = await api.get('/staff');
  
  container.innerHTML = `
    <div class="card">
      <h3>Staff Directory</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Name</th>
            <th>Role</th>
            <th>Specialty</th>
            <th>Phone</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${staff.map(s => `
            <tr>
              <td>${s.name}</td>
              <td>${s.role}</td>
              <td>${s.specialty}</td>
              <td>${s.phone}</td>
              <td>${s.active ? 'Active' : 'Inactive'}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}
