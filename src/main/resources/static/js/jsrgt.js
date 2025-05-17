const loginForm = document.getElementById("login-form");
const inpusername = document.getElementById('username-field');
const inppassword = document.getElementById('password-field'); 
const inprptpassword = document.getElementById('repeatpassword-field');
const inpemail = document.getElementById('email-field');

let users = JSON.parse(localStorage.getItem('users')) || [];

loginForm.addEventListener('submit', (e) => {
    e.preventDefault();

    if (inppassword.value !== inprptpassword.value) {
        alert('Пароли не совпадают');
        inppassword.value = '';
        inprptpassword.value = '';
        return; 
    }

    const newUser = {
        name: inpusername.value,
        password: inppassword.value,
        email: inpemail.value
    };

    const userExists = users.some(u => u.name === newUser.name || u.email === newUser.email);

    if (userExists) {
        alert('Пользователь с таким именем или email уже существует');
        inpemail.value = '';
        inpusername.value = '';
        inppassword.value = '';
        inprptpassword.value = '';
        return; 
    }

    users.push(newUser);
    localStorage.setItem('users', JSON.stringify(users));

    async function sendData(users) {
        try {
            const response = await fetch('http://localhost:3000/save-data', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(users)
            });

            if (response.ok) {
                const result = await response.text();
                console.log(result);
            } else {
                console.error("Ошибка отправки данных:", response.status);
            }
        } catch (error) {
            console.error("Ошибка:", error);
        }
    }

    sendData(users);

    window.location.href = 'login.html';
});
