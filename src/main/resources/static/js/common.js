const LoadingOverlay = (() => {
    const overlay = document.createElement('div');
    overlay.id = 'loading-overlay';
    overlay.className = 'position-fixed top-0 start-0 vw-100 vh-100 bg-white bg-opacity-75 d-flex justify-content-center align-items-center d-none';
    overlay.style.zIndex = '1050';
    overlay.innerHTML =
    `
        <div class="spinner-border text-primary" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    `;

    document.body.appendChild(overlay);

  return {
    show: () => overlay.classList.remove('d-none'),
    hide: () => overlay.classList.add('d-none')
  };
})();

const getAuthHeaders = () => {
    const token = sessionStorage.getItem('token');
    return token ? {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
    } : {};
}

const redirect = (url, replace) => replace ? window.location.replace(url) : window.location.href = url;

const hasToken = () => !!sessionStorage.getItem('token');

const logout = () => {
    sessionStorage.removeItem('token');
    redirect('Login.html', true);
}

const getResponseData = async (response) => {
    if (response.status === 403) {
        logout();
        throw new Error('Logged out due to inactivity');
    }
    try {
        const data = await response.json();
        if (response.ok) {
            return data;
        } else {
            throw new Error(data.error);
        }
    } catch (error) {
        error.message ||= 'Unknown error occured';
        throw error;
    }
}
