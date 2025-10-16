document.addEventListener('DOMContentLoaded', () => {
    const loginButton = document.getElementById('register-button');
    const userInfoContainer = document.getElementById('users-infos');
    const currentUser = JSON.parse(localStorage.getItem('currentUser')); 

    
    if (currentUser && currentUser.email) {
        console.log('Текущий пользователь:', currentUser);

        loginButton.style.display = 'none'; 
        userInfoContainer.innerHTML = `
            <a href="userpage.html">
                <img src="img/character-design.png" alt="" 
                     style="width: 48px; height: 48px; position: relative; margin-bottom: 75px;  left: 15px;">
            </a>
            <button id="logout-button" style="position: relative; bottom: 60px; left: 90px;">
                Выйти
            </button>
        `;

       
        const logoutButton = document.getElementById('logout-button');
        logoutButton.addEventListener('click', () => {
            localStorage.removeItem('currentUser'); 
            loginButton.style.display = 'block';
            userInfoContainer.innerHTML = ''; 
            console.log('Вы успешно вышли из системы!');
        });
    } else {
        console.log('Пользователь не авторизован');
    }

 
    loginButton.addEventListener('click', (e) => {
        e.preventDefault();
        window.location.href = 'login.html';
    });
});