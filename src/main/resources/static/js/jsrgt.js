document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById("login-form");
    const inpname = document.getElementById('name-field');
    const inppassword = document.getElementById('password-field'); 
    const inprptpassword = document.getElementById('repeatpassword-field');
    const inpemail = document.getElementById('email-field');

    if (loginForm) {
        loginForm.addEventListener('submit', function(e) {
            if (inppassword.value !== inprptpassword.value) {
                e.preventDefault();
                alert('Пароли не совпадают');
                inppassword.value = '';
                inprptpassword.value = '';
            }
        });
    }
});
