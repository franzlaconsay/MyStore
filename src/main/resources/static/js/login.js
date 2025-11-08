(() => {
    hasToken() ? window.location.replace('Products.html') : null;

    const username = document.querySelector('input[name="username"]');
    const password = document.querySelector('input[name="password"]');
    const loginBtn = document.getElementById('submit');

    const login = async () => {
        if (!username.value.trim() || !password.value.trim()) {
            alert('Username and Password are required');
            return;
        }
        LoadingOverlay.show();
        try {
            const response = await fetch('/auth/login', {
				method: 'POST',
				headers: {
					'Content-Type': 'application/json'
				},
				body: JSON.stringify({
                    username: username.value,
                    password: password.value
                })
			});
            const data = await getResponseData(response);
            sessionStorage.setItem('token', data.token);
			redirect('Products.html', true);
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    }

    loginBtn.addEventListener('click', login);
    username.addEventListener('keypress', (e) => e.key === 'Enter' ? login() : null);
    password.addEventListener('keypress', (e) => e.key === 'Enter' ? login() : null);
})();
