(async () => {
    const navbarContainer = document.getElementById('navbarContainer');
    
    if (!navbarContainer) {
        return;
    }

    try {
        const response = await fetch('Navbar.html');
        const html = await response.text();
        document.getElementById('navbarContainer').innerHTML = html;
        const currentPage = window.location.pathname.split('/').pop();
        const navLinks = document.querySelectorAll('.nav-link');

        navLinks.forEach(link => {
            const linkPage = link.getAttribute('href');
            if (linkPage === currentPage) {
                link.classList.add('text-primary', 'fw-semibold');
            } else {
                link.classList.remove('text-primary', 'fw-semibold');
            }
        });

        document.getElementById('logout').addEventListener('click', () => {
            if (!confirm("Are you sure to logout?")) {
                return;
            }
            logout();
        });
    } catch (error) {
        console.error(error.message);
    }
})();
