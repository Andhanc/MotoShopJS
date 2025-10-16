document.addEventListener('DOMContentLoaded', () => {
    const userInfoContainer = document.getElementById('users-infos');
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    if (userInfoContainer && currentUser && currentUser.email) {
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
        logoutButton.addEventListener('click', () => {
            localStorage.removeItem('currentUser'); 
            userInfoContainer.innerHTML = ''; 
            console.log('Вы успешно вышли из системы!');
        });
    } else {
        console.log('Пользователь не авторизован');
    }
    fetchProducts();
    // Корзина и выбор размера
    const addToCartBtn = document.getElementById('add-to-cart-btn');
    let selectedSize = '';
    document.getElementById('first-btn').addEventListener('click', () => {
        selectedSize = '46';
        highlightSizeButton('first-btn');
    });
    document.getElementById('second-btn').addEventListener('click', () => {
        selectedSize = '48';
        highlightSizeButton('second-btn');
    });
    document.getElementById('third-btn').addEventListener('click', () => {
        selectedSize = '50';
        highlightSizeButton('third-btn');
    });
    document.getElementById('fourth-btn').addEventListener('click', () => {
        selectedSize = '52';
        highlightSizeButton('fourth-btn');
    });
    document.getElementById('fifth-btn').addEventListener('click', () => {
        selectedSize = '54';
        highlightSizeButton('fifth-btn');
    });
    function highlightSizeButton(buttonId) {
        const buttons = document.querySelectorAll('.size button');
        buttons.forEach(button => {
            button.classList.remove('selected');
        });
        document.getElementById(buttonId).classList.add('selected');
    }
    if (addToCartBtn) {
        addToCartBtn.addEventListener('click', () => {
            const currentUser = JSON.parse(localStorage.getItem('currentUser'));
            if (!currentUser) {
                alert('Вы должны быть авторизованы, чтобы добавлять товары в корзину.');
                return;
            }
            const productId = addToCartBtn.getAttribute('data-product-id');
            fetch(`/api/cart/${currentUser.id}/add?productId=${productId}&quantity=1&category=trousers`, {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json'
                }
            })
            .then(response => {
                if (!response.ok) {
                    throw new Error('Ошибка при добавлении в корзину');
                }
                return response.json();
            })
            .then(data => {
                alert('Товар успешно добавлен в корзину!');
            })
            .catch(error => {
                alert('Ошибка при добавлении товара в корзину');
                console.log(error.message);
            });
        });
    }
    // Кнопки размеров (визуальное выделение)
    const firstBtn = document.getElementById('first-btn');
    const secondBtn = document.getElementById('second-btn');
    const thirdBtn = document.getElementById('third-btn');
    const fourthBtn = document.getElementById('fourth-btn');
    const fifthBtn = document.getElementById('fifth-btn');
    function resetActiveButtons() {
        firstBtn.classList.remove('active');
        secondBtn.classList.remove('active');
        thirdBtn.classList.remove('active');
        fourthBtn.classList.remove('active');
        fifthBtn.classList.remove('active');
    }
    firstBtn.addEventListener('click', () => {
        resetActiveButtons();
        firstBtn.classList.add('active');
    });
    secondBtn.addEventListener('click', () => {
        resetActiveButtons();
        secondBtn.classList.add('active');
    });
    thirdBtn.addEventListener('click', () => {
        resetActiveButtons();
        thirdBtn.classList.add('active');
    });
    fourthBtn.addEventListener('click', () => {
        resetActiveButtons();
        fourthBtn.classList.add('active');
    });
    fifthBtn.addEventListener('click', () => {
        resetActiveButtons();
        fifthBtn.classList.add('active');
    });
});

async function fetchProducts() {
    try {
        const response = await fetch('/api/trousers');
        if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`);
        const products = await response.json();
        renderProducts(products);
        addModalFunctionality();
    } catch (error) {
        console.error('Ошибка при загрузке товаров:', error);
    }
}

function renderProducts(products) {
    const list = document.getElementById('products-list');
    if (!list) {
        console.log('Контейнер products-list не найден!');
        return;
    }
    list.innerHTML = products.map(product => `
        <div class="product">
            <img src="/api/trousers/${product.id}/image" alt="${product.brand} ${product.model}">
            <p>Брюки ${product.brand} ${product.model}</p>
            <h3>${product.price} руб.</h3>
            <hr>
            <button class="quick-view-btn"
                data-id="${product.id}"
                data-title="Брюки ${product.brand} ${product.model}"
                data-image="/api/trousers/${product.id}/image"
                data-description=""
                data-price="${product.price} руб.">
                Быстрый просмотр
            </button>
        </div>
    `).join('');
}

function addModalFunctionality() {
    const quickViewButtons = document.querySelectorAll('.quick-view-btn');
    const modalOverlay = document.querySelector('.modal-overlay');
    const closeModalBtn = document.querySelector('.close-modal');
    const modalImage = document.getElementById('modal-image');
    const modalTitle = document.getElementById('modal-title');
    const modalDescription = document.getElementById('modal-description');
    const modalPrice = document.getElementById('modal-price');
    const addToCartBtn = document.getElementById('add-to-cart-btn');
    quickViewButtons.forEach(button => {
        button.addEventListener('click', () => {
            const productId = button.getAttribute('data-id');
            const image = button.getAttribute('data-image');
            const title = button.getAttribute('data-title');
            const description = button.getAttribute('data-description');
            const price = button.getAttribute('data-price');
            modalImage.src = image;
            modalTitle.innerText = title;
            modalDescription.innerText = description;
            modalPrice.innerText = price;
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



