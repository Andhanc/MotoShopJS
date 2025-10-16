document.addEventListener('DOMContentLoaded', () => {
    // Авторизация и отображение пользователя
    const userInfoContainer = document.getElementById('users-infos');
    if (userInfoContainer) {
        const currentUser = JSON.parse(localStorage.getItem('currentUser')); 

        if (currentUser && currentUser.email) {
            console.log('Текущий пользователь:', currentUser);

            userInfoContainer.innerHTML = `
                <a href="userpage.html">
                    <img src="img/character-design.png" alt="" 
                         style="width: 48px; height: 48px; position: relative; margin-bottom: 75px;  left: 45px;">
                </a>
                <button id="logout-button" style="position: relative; bottom: 60px; left: 120px;">
                    Выйти
                </button>
            `;

            const logoutButton = document.getElementById('logout-button');
            if (logoutButton) {
                logoutButton.addEventListener('click', () => {
                    localStorage.removeItem('currentUser'); 
                    userInfoContainer.innerHTML = ''; 
                    console.log('Вы успешно вышли из системы!');
                });
            }
        } else {
            console.log('Пользователь не авторизован');
        }
    }

    // Инициализация модального окна и корзины
    addModalFunctionality();
    initializeCart();
});

function addModalFunctionality() {
    const quickViewButtons = document.querySelectorAll('.quick-view-btn');
    const modalOverlay = document.querySelector('.modal-overlay');
    const closeModalBtn = document.querySelector('.close-modal');

    if (!modalOverlay || !closeModalBtn) {
        console.error('Не найдены элементы модального окна');
        return;
    }

    const modalImage = document.getElementById('modal-image');
    const modalTitle = document.getElementById('modal-title');
    const modalDescription = document.getElementById('modal-description');
    const modalPrice = document.getElementById('modal-price');

    if (!modalImage || !modalTitle || !modalDescription || !modalPrice) {
        console.error('Не найдены элементы содержимого модального окна');
        return;
    }

    quickViewButtons.forEach(button => {
        button.addEventListener('click', () => {
            const image = button.getAttribute('data-image');
            const title = button.getAttribute('data-title');
            const description = button.getAttribute('data-description');
            const price = button.getAttribute('data-price');
            const productId = button.getAttribute('data-product-id');

            modalImage.src = image;
            modalTitle.innerText = title;
            modalDescription.innerText = description;
            modalPrice.innerText = price;

            // Устанавливаем ID товара для кнопки добавления в корзину
            const addToCartBtn = document.getElementById('add-to-cart-btn');
            if (addToCartBtn) {
                addToCartBtn.setAttribute('data-product-id', productId);
            }

            modalOverlay.classList.add('visible');
        });
    });

    closeModalBtn.addEventListener('click', () => {
        modalOverlay.classList.remove('visible');
    });

    modalOverlay.addEventListener('click', (event) => {
        if (event.target === modalOverlay) {
            modalOverlay.classList.remove('visible');
        }
    });
}

function initializeCart() {
    const addToCartBtn = document.getElementById('add-to-cart-btn');
    if (!addToCartBtn) {
        console.error('Не найдена кнопка добавления в корзину');
        return;
    }

    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    if (!currentUser) {
        console.log('Пользователь не авторизован');
        return;
    }

    let selectedSize = '';

    // Обработчики для кнопок размеров
    const sizeButtons = {
        'first-btn': '46',
        'second-btn': '48',
        'third-btn': '50',
        'fourth-btn': '52',
        'fifth-btn': '54'
    };

    Object.entries(sizeButtons).forEach(([buttonId, size]) => {
        const button = document.getElementById(buttonId);
        if (button) {
            button.addEventListener('click', () => {
                selectedSize = size;
                highlightSizeButton(buttonId);
            });
        }
    });

    function highlightSizeButton(buttonId) {
        const buttons = document.querySelectorAll('.size button');
        buttons.forEach(button => {
            button.classList.remove('selected');
            button.classList.remove('active');
        });
        const selectedButton = document.getElementById(buttonId);
        if (selectedButton) {
            selectedButton.classList.add('selected');
            selectedButton.classList.add('active');
        }
    }

    addToCartBtn.addEventListener('click', () => {
        if (!selectedSize) {
            console.log('Пожалуйста, выберите размер товара.');
            return;
        }
        const productId = addToCartBtn.getAttribute('data-product-id');
        fetch(`/api/cart/add?productId=${productId}&size=${selectedSize}&category=jacket`, {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            }
        })
        .then(response => {
            if (response.status === 401 || response.status === 403) {
                console.log('Ваша сессия истекла, пожалуйста, войдите заново.');
                window.location.href = '/login';
                throw new Error('Unauthorized');
            }
            if (!response.ok) {
                return response.text().then(text => { throw new Error(text || 'Ошибка при добавлении в корзину'); });
            }
            return response.json();
        })
        .then(data => {
            console.log('Товар добавлен в корзину!');
            document.querySelector('.modal-overlay').classList.remove('visible');
            console.log('Перейдите в личный кабинет чтобы оформить покупку');
        })
        .catch(error => {
            if (error.message !== 'Unauthorized') {
                console.log(error.message || error);
            }
        });
    });
}




