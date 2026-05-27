const API_URL = '/api/v1';

const api = {
  getToken: () => localStorage.getItem('token'),
  setToken: (token) => localStorage.setItem('token', token),
  clearToken: () => localStorage.removeItem('token'),

  async request(endpoint, options = {}) {
    const headers = {
      'Content-Type': 'application/json',
      ...options.headers
    };
    const token = this.getToken();
    if (token) {
      headers['Authorization'] = `Bearer ${token}`;
    }

    const response = await fetch(`${API_URL}${endpoint}`, {
      ...options,
      headers
    });

    if (response.status === 401 && endpoint !== '/auth/login') {
      this.clearToken();
      app.showLogin();
      throw new Error('Unauthorized');
    }

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'API Request Failed');
    }

    // Return text or JSON based on content type
    const contentType = response.headers.get('content-type');
    if (contentType && contentType.includes('application/json')) {
      return response.json();
    }
    return null;
  },

  async get(endpoint) { return this.request(endpoint); },
  async post(endpoint, data) { return this.request(endpoint, { method: 'POST', body: JSON.stringify(data) }); },
  async put(endpoint, data) { return this.request(endpoint, { method: 'PUT', body: JSON.stringify(data) }); },
  async delete(endpoint) { return this.request(endpoint, { method: 'DELETE' }); }
};

const app = {
  init() {
    this.bindEvents();
    if (api.getToken()) {
      this.showApp();
    } else {
      this.showLogin();
    }
  },

  bindEvents() {
    document.getElementById('loginForm').addEventListener('submit', async (e) => {
      e.preventDefault();
      const email = document.getElementById('loginEmail').value;
      const password = document.getElementById('loginPassword').value;
      try {
        const res = await api.post('/auth/login', { email, password });
        api.setToken(res.token);
        localStorage.setItem('user', JSON.stringify(res.user));
        document.getElementById('loginError').style.display = 'none';
        this.showApp();
      } catch (err) {
        const errDiv = document.getElementById('loginError');
        errDiv.textContent = 'Invalid credentials';
        errDiv.style.display = 'block';
      }
    });



    document.getElementById('newAppointmentForm').addEventListener('submit', async (e) => {
      e.preventDefault();
      let customerId = document.getElementById('apptCustomer').value;
      const serviceId = document.getElementById('apptService').value;
      const stylistId = document.getElementById('apptStylist').value;
      
      // Start time from input comes as YYYY-MM-DDThh:mm. Add seconds if backend expects ISO.
      let startTime = document.getElementById('apptTime').value;
      if (startTime.length === 16) startTime += ':00';
      
      try {
        // If "new" is selected, create the customer in the database first!
        if (customerId === 'new') {
          const newName = document.getElementById('newCustomerName').value;
          const newPhone = document.getElementById('newCustomerPhone').value;
          if (!newName || !newPhone) {
             ui.showToast('Please provide both Name and Phone for the new customer.', 'error');
             return;
          }
          const newCust = await api.post('/customers', { name: newName, phone: newPhone, email: '', tier: 'BRONZE' });
          customerId = newCust.id;
        }
        await api.post('/appointments', {
          customerId: parseInt(customerId),
          serviceId: parseInt(serviceId),
          stylistId: parseInt(stylistId),
          startTime: startTime,
          status: 'SCHEDULED'
        });
        ui.showToast('Appointment booked successfully!', 'success');
        closeModal();
        // Refresh whatever page is active
        const activePage = document.querySelector('.nav-item.active').dataset.page;
        this.loadPage(activePage);
      } catch (err) {
        ui.showToast('Failed to book appointment: ' + err.message, 'error');
      }
    });

    document.querySelectorAll('.nav-item[data-page]').forEach(link => {
      link.addEventListener('click', (e) => {
        e.preventDefault();
        document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));
        e.currentTarget.classList.add('active');
        this.loadPage(e.currentTarget.dataset.page);
      });
    });
  },

  showLogin() {
    document.getElementById('appLayout').style.display = 'none';
    document.getElementById('loginPage').style.display = 'flex';
  },

  showApp() {
    document.getElementById('loginPage').style.display = 'none';
    document.getElementById('appLayout').style.display = 'flex';
    const user = JSON.parse(localStorage.getItem('user') || '{}');
    document.getElementById('userName').textContent = user.name || 'User';
    this.loadPage('dashboard');
  },

  async loadPage(page) {
    const content = document.getElementById('pageContent');
    content.innerHTML = '<p>Loading...</p>';
    try {
      if (page === 'dashboard') await render_dashboard(content);
      else if (page === 'appointments') await render_appointments(content);
      else if (page === 'customers') await render_customers(content);
      else if (page === 'services') await render_services(content);
      else if (page === 'staff') await render_staff(content);
      else if (page === 'inventory') await render_inventory(content);
      else if (page === 'billing') await render_billing(content);
    } catch (err) {
      content.innerHTML = `<p style="color:red">Error loading page: ${err.message}</p>`;
    }
  }
};

const ui = {
  showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.textContent = message;
    document.getElementById('toastContainer').appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
  }
};

window.onload = () => app.init();

function getTodayStr() {
  const d = new Date();
  return d.toISOString().split('T')[0];
}

window.closeModal = function() {
  document.getElementById('modalOverlay').classList.remove('active');
};

window.openNewAppointmentModal = async function() {
  try {
    const [customers, services, staff] = await Promise.all([
      api.get('/customers'),
      api.get('/services'),
      api.get('/staff')
    ]);

    const custSelect = document.getElementById('apptCustomer');
    custSelect.innerHTML = `<option value="new">-- Add New Customer Manually --</option>` + 
                           customers.map(c => `<option value="${c.id}">${c.name}</option>`).join('');
    
    // Reset toggle
    document.getElementById('newCustomerFields').style.display = 'block';

    const svcSelect = document.getElementById('apptService');
    svcSelect.innerHTML = services.map(s => `<option value="${s.id}">${s.name} (₹${s.price})</option>`).join('');

    const staffSelect = document.getElementById('apptStylist');
    staffSelect.innerHTML = staff.filter(s => s.active).map(s => `<option value="${s.id}">${s.name} - ${s.specialty}</option>`).join('');

    document.getElementById('apptTime').value = '';
    document.getElementById('modalOverlay').classList.add('active');
  } catch (err) {
    ui.showToast('Error loading form data: ' + err.message, 'error');
  }
};

window.toggleNewCustomerFields = function() {
  const isNew = document.getElementById('apptCustomer').value === 'new';
  document.getElementById('newCustomerFields').style.display = isNew ? 'block' : 'none';
  document.getElementById('newCustomerName').required = isNew;
  document.getElementById('newCustomerPhone').required = isNew;
};
