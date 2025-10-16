document.addEventListener('DOMContentLoaded', () => {
    const userInfoContainer = document.getElementById('users-infos');
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    console.log('localStorage[currentUser]:', localStorage.getItem('currentUser'));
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

    // --- Логика выбора размера ---
    let selectedSize = '';
    document.getElementById('first-btn').addEventListener('click', () => {
        selectedSize = 'M';
        highlightSizeButton('first-btn');
    });
    document.getElementById('second-btn').addEventListener('click', () => {
        selectedSize = 'L';
        highlightSizeButton('second-btn');
    });
    document.getElementById('third-btn').addEventListener('click', () => {
        selectedSize = 'XL';
        highlightSizeButton('third-btn');
    });
    document.getElementById('fourth-btn').addEventListener('click', () => {
        selectedSize = 'XXL';
        highlightSizeButton('fourth-btn');
    });
    function highlightSizeButton(buttonId) {
        const buttons = document.querySelectorAll('.size button');
        buttons.forEach(button => {
            button.classList.remove('selected');
        });
        document.getElementById(buttonId).classList.add('selected');
    }

    // --- Обработчик на кнопку "Добавить в корзину" ---
    const addToCartBtn = document.getElementById('add-to-cart-btn');
    if (!addToCartBtn) {
        console.log('Кнопка addToCartBtn не найдена в DOM!');
    }
    if (addToCartBtn) {
        addToCartBtn.addEventListener('click', () => {
            const currentUser = JSON.parse(localStorage.getItem('currentUser'));
            if (!currentUser) {
                alert('Вы должны быть авторизованы, чтобы добавлять товары в корзину.');
                console.log('currentUser отсутствует в localStorage при клике на корзину');
                return;
            }
            if (!selectedSize) {
                alert('Пожалуйста, выберите размер товара.');
                return;
            }
            const productId = addToCartBtn.getAttribute('data-product-id');
            fetch(`/api/cart/${currentUser.id}/add?productId=${productId}&quantity=1&category=helmet`, {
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
                const modalOverlay = document.querySelector('.modal-overlay');
                if (modalOverlay) modalOverlay.classList.remove('visible');
            })
            .catch(error => {
                alert('Ошибка при добавлении товара в корзину');
                console.log(error.message);
            });
        });
    }
});

async function fetchProducts() {
    try {
        const response = await fetch('/api/helmets');
        if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`);
        const products = await response.json();
        renderProducts(products);
        addModalFunctionality();
    } catch (error) {
        console.error('Ошибка при загрузке товаров:', error);
    }
}

/* function renderCharacteristics(products){
    const characteristics = document.getElementById('characteristics')
    characteristics.innerHTML = products.map(product => `
        <p>${product.helmet_brand_name}</p>
   `).join('');
}
 */

function renderProducts(products) {
    const list = document.getElementById('products-list');
    if (!list) {
        console.log('Контейнер products-list не найден!');
        return;
    }
    list.innerHTML = products.map(product => `
        <div class="product">
            <img src="/api/helmets/${product.id}/image" alt="${product.brand} ${product.model}">
            <p>Шлем ${product.brand} ${product.model}</p>
            <h3>${product.price} руб.</h3>
            <hr>
            <button class="quick-view-btn"
                data-id="${product.id}"
                data-title="Шлем ${product.brand} ${product.model}"
                data-image="/api/helmets/${product.id}/image"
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
                console.log('productId установлен в addToCartBtn:', productId);
            } else {
                console.log('addToCartBtn не найден при открытии модального окна!');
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

const firstBtn = document.getElementById('first-btn');
const secondBtn = document.getElementById('second-btn');
const thirdBtn = document.getElementById('third-btn');
const fourthBtn = document.getElementById('fourth-btn');

function resetActiveButtons() {
    firstBtn.classList.remove('active');
    secondBtn.classList.remove('active');
    thirdBtn.classList.remove('active');
    fourthBtn.classList.remove('active');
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

fetchProducts(); 



