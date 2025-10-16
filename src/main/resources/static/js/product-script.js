// Получение типа товара из URL
function getProductType() {
    const path = window.location.pathname;
    return path.split('/').pop().replace('.html', '');
}

// Загрузка данных о товарах
document.addEventListener('DOMContentLoaded', function() {
    const productType = getProductType();
    fetch(`/api/${productType}`)
        .then(response => response.json())
        .then(data => {
            displayProducts(data);
        })
        .catch(error => {
            console.error('Ошибка при загрузке данных:', error);
        });
});

// Отображение товаров на странице
function displayProducts(products) {
    const productElements = [
        'product-first', 'product-second', 'product-third', 'product-fourth',
        'product-fifth', 'product-sixth', 'product-seventh', 'product-eighth'
    ];

    productElements.forEach((productId, index) => {
        if (products[index]) {
            const productElement = document.getElementById(productId);
            const product = products[index];
            
            productElement.innerHTML = `
                <img src="${product.image}" alt="${product.name}">
                <h3>${product.name}</h3>
                <p>${product.price} ₽</p>
            `;

            productElement.addEventListener('click', () => showModal(product));
        }
    });
}

// Показ модального окна
function showModal(product) {
    const modal = document.querySelector('.modal-overlay');
    const modalTitle = document.getElementById('modal-title');
    const modalImage = document.getElementById('modal-image');
    const modalDescription = document.getElementById('modal-description');
    const modalPrice = document.getElementById('modal-price');

    modalTitle.textContent = product.name;
    modalImage.src = product.image;
    modalDescription.textContent = product.description;
    modalPrice.textContent = `${product.price} ₽`;

    modal.classList.remove('hidden');

    // Обработчик закрытия модального окна
    const closeModal = document.querySelector('.close-modal');
    closeModal.onclick = () => {
        modal.classList.add('hidden');
    };

    // Закрытие по клику вне модального окна
    modal.onclick = (e) => {
        if (e.target === modal) {
            modal.classList.add('hidden');
        }
    };

    // Обработка выбора размера
    const sizeButtons = document.querySelectorAll('.size button');
    sizeButtons.forEach(button => {
        button.onclick = () => {
            sizeButtons.forEach(btn => btn.classList.remove('selected'));
            button.classList.add('selected');
        };
    });

    // Добавление в корзину
    const addToCartBtn = document.getElementById('add-to-cart-btn');
    addToCartBtn.onclick = () => {
        const selectedSize = document.querySelector('.size button.selected');
        if (!selectedSize) {
            console.log('Пожалуйста, выберите размер');
            return;
        }

        const size = selectedSize.querySelector('p').textContent;
        addToCart(product.id, size);
    };
}

// Добавление в корзину
function addToCart(productId, size) {
    const productType = getProductType();
    fetch('/api/cart/add', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({
            productId: productId,
            productType: productType,
            size: size
        })
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            console.log('Товар добавлен в корзину');
            document.querySelector('.modal-overlay').classList.add('hidden');
        } else {
            console.log('Ошибка при добавлении товара в корзину');
        }
    })
    .catch(error => {
        console.error('Ошибка:', error);
        console.log('Произошла ошибка при добавлении товара в корзину');
    });
}

// Обработка кнопки входа
document.getElementById('register-button').addEventListener('click', function() {
    window.location.href = '/login';
}); 