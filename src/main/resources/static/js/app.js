async function submitLogin(event) {
    event.preventDefault();
    const form = event.target;
    const payload = {
        email: form.email.value,
        password: form.password.value,
    };

    const response = await fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
    });

    const body = await response.json();
    const message = document.getElementById('loginMessage');

    if (!response.ok) {
        message.textContent = body.message || 'Login failed';
        message.className = 'text-red-800 bg-red-100 px-3 py-2 rounded';
        return;
    }

    localStorage.setItem('sms-token', body.token);
    localStorage.setItem('sms-role', (body.roles && body.roles[0]) || 'ROLE_STUDENT');
    message.textContent = 'Login successful. Redirecting...';
    message.className = 'text-green-800 bg-green-100 px-3 py-2 rounded';
    setTimeout(() => {
        const role = localStorage.getItem('sms-role');
        if (role === 'ROLE_ADMIN') {
            window.location.href = '/dashboard/admin';
        } else if (role === 'ROLE_FACULTY') {
            window.location.href = '/dashboard/faculty';
        } else {
            window.location.href = '/dashboard/student';
        }
    }, 700);
}

async function loadAdminDashboard() {
    const token = localStorage.getItem('sms-token');
    if (!token) {
        return;
    }

    const response = await fetch('/api/dashboard/admin', {
        headers: { Authorization: `Bearer ${token}` },
    });

    if (!response.ok) {
        return;
    }

    const data = await response.json();
    const map = {
        totalStudents: data.totalStudents,
        totalFaculty: data.totalFaculty,
        totalDepartments: data.totalDepartments,
        totalCourses: data.totalCourses,
    };

    Object.entries(map).forEach(([key, value]) => {
        const element = document.querySelector(`[data-stat="${key}"]`);
        if (element) {
            element.textContent = value;
        }
    });
}

document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', submitLogin);
    }

    if (document.body.dataset.page === 'admin-dashboard') {
        loadAdminDashboard();
    }
});
