(() => {
    const username = document.querySelector('input[name="username"]');
    const password = document.querySelector('input[name="password"]');
    const password2 = document.querySelector('input[name="password2"]');
    const submitBtn = document.getElementById('submit');

    submitBtn.addEventListener('click', async () => {
        if (!username.value.trim() || !password.value.trim()) {
            alert('Username and Password are required');
            return;
        }
        if (password.value !== password2.value) {
            alert('Passwords do not match');
            return;
        }
        LoadingOverlay.show();
        try {
            const response = await fetch('/api/accounts', {
				method: 'POST',
				headers: {
					'Content-Type': 'application/json'
				},
				body: JSON.stringify({
                    username: username.value,
                    password: password.value
                })
			});
            await getResponseData(response);
            alert('Successfully registered');
			redirect('/Login.html', true);
        } catch (error) {
            alert(error.message);
        } finally {
            LoadingOverlay.hide();
        }
    });
})();
