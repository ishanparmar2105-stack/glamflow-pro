async function render_billing(container) {
  document.getElementById('pageTitle').textContent = 'Billing & GST';
  const invoices = await api.get('/billing/invoices');
  
  container.innerHTML = `
    <div class="card">
      <h3>Invoices</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Invoice ID</th>
            <th>Date</th>
            <th>Subtotal</th>
            <th>GST (18%)</th>
            <th>Total</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${invoices.map(inv => `
            <tr>
              <td>INV-${inv.id.toString().padStart(4, '0')}</td>
              <td>${new Date(inv.createdAt).toLocaleDateString()}</td>
              <td>₹${inv.subtotal}</td>
              <td>₹${inv.gstAmount}</td>
              <td>₹${inv.total}</td>
              <td>${inv.paymentStatus}</td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}
