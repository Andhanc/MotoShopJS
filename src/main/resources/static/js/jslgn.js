const loginButton = document.getElementById("login-form");
const inpemail = document.getElementById('email-field');
const inppassword = document.getElementById('password-field');

loginButton.addEventListener('submit', (e) => {
    e.preventDefault();

    if (inpemail.value.trim() === '' || inppassword.value.trim() === '') {
        alert('Заполните все поля');
        return;
    }

    if(inpemail.value == 'admin@gmail.com' || inppassword.value == 'admin'){
        window.location.href = 'admin.html';
    }

    const users = JSON.parse(localStorage.getItem('users')) || [];
    const email = inpemail.value.trim();
    const password = inppassword.value.trim();

    const user = users.find(u => u.email === email);

    if (!user) {
        alert('Пользователь не найден');
        return;
    }

    if (user.password !== password) {
        alert('Неверный пароль');
        inppassword.value = '';
        return;
    }

    localStorage.setItem('currentUser', JSON.stringify(user));
    console.log('Авторизованный пользователь:', user);

    
    window.location.href = 'index.html';
});

const registerButton = document.getElementById('register-button');
registerButton.addEventListener('click', () => {
    window.location.href = 'register.html';
});
