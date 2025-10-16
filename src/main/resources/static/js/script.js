// Инициализация слайдера Swiper
document.addEventListener('DOMContentLoaded', function() {
    new Swiper('.swiper-container', {
        slidesPerView: 1,
        spaceBetween: 30,
        loop: true,
        pagination: {
            el: '.swiper-pagination',
            clickable: true,
        },
        navigation: {
            nextEl: '.swiper-button-next',
            prevEl: '.swiper-button-prev',
        },
        breakpoints: {
            640: {
                slidesPerView: 2,
            },
            1024: {
                slidesPerView: 3,
            }
        }
    });
});

// Обработка клика по товарам
document.querySelectorAll('#first-items, #second-items').forEach(item => {
    item.addEventListener('click', function(e) {
        const href = this.getAttribute('href');
        if (href) {
            window.location.href = href;
        }
    });
});

// Анимация при скролле
window.addEventListener('scroll', function() {
    const elements = document.querySelectorAll('.info, #products-firts, #products-second, .infos');
    elements.forEach(element => {
        const position = element.getBoundingClientRect();
        if (position.top < window.innerHeight && position.bottom >= 0) {
            element.style.opacity = '1';
            element.style.transform = 'translateY(0)';
        }
    });
});

// Обработка формы поиска
const searchForm = document.querySelector('form[action="/search"]');
if (searchForm) {
    searchForm.addEventListener('submit', function(e) {
        e.preventDefault();
        const searchQuery = this.querySelector('input[name="query"]').value;
        if (searchQuery.trim()) {
            window.location.href = `/search?query=${encodeURIComponent(searchQuery)}`;
        }
    });
}

// Добавление товара в корзину
function addToCart(productId) {
    fetch('/cart/add', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ productId: productId })
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            console.log('Товар добавлен в корзину');
        } else {
            console.log('Ошибка при добавлении товара в корзину');
        }
    })
    .catch(error => {
        console.error('Ошибка:', error);
        console.log('Произошла ошибка при добавлении товара в корзину');
    });
} 