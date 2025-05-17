document.addEventListener('DOMContentLoaded', () => {
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));

    if (!currentUser) {
        alert('Вы не авторизованы. Перенаправление на страницу входа.');
        window.location.href = 'login.html';
        return;
    }

    const userCartKey = `cart_user_${currentUser.email}`;
    const userInfo = document.getElementById('userinfo');
    const cartContainer = document.getElementById('cart-container');
    let userCart = JSON.parse(localStorage.getItem(userCartKey)) || [];

    userInfo.innerHTML = `
        <h3>${currentUser.name}</h3>
        <h3>${currentUser.email}</h3>
        <h3>Количество товаров в корзине: ${userCart.length}</h3>
    `;

    const updateCartUI = () => {
        cartContainer.innerHTML = '';
    
        if (userCart.length === 0) {
            cartContainer.innerHTML = '<p>Ваша корзина пуста.</p>';
        } else {
            userCart.forEach((item, index) => {
                const productElement = document.createElement('div');
                productElement.classList.add('cart-item');
    
                productElement.innerHTML = `
                    <img src="${item.image}" alt="${item.title}" class="cart-item-image">
                    <h3>${item.title}</h3>
                    <h3>Размер ${item.size}</h3>
                    <h3>${item.price}</h3>
                    <button id="order-btn" data-index="${index}" style="width: 115px; height: 35px;">Удалить</button>
                `;
                cartContainer.appendChild(productElement);
            });
        }
    
        userInfo.innerHTML = `
            <h3>${currentUser.name}</h3>
            <h3>${currentUser.email}</h3>
            <h3>Количество товаров в корзине: ${userCart.length}</h3>
            <div style="display: flex; align-items: center; gap: 10px;">
                <button id="buybtn" style="width: 115px; height: 35px; font-size: 14px">Заказать</button>
                <div class="burger-menu">
                    <button id="burger-btn" style="width: 125px; height: 35px;">Отсортировать</button>
                    <div class="dropdown" id="dropdown-menu">
                        <button id="sort-price" style="width: 125px; height: 35px;">Возр цена</button>
                        <button id="sort-last-first" style="width: 125px; height: 35px;">Убыв цена</button>
                        <button id="sort-first-last" style="width: 125px; height: 35px;">По алфавиту</button>
                    </div>
                </div>
            </div>
        `;
    
        const burgerBtn = document.getElementById("burger-btn");
        const dropdownMenu = document.getElementById("dropdown-menu");
    
        burgerBtn.addEventListener("click", () => {
            dropdownMenu.classList.toggle("show");
        });
    
        document.addEventListener("click", (event) => {
            if (!event.target.closest(".burger-menu")) {
                dropdownMenu.classList.remove("show");
            }
        });
    
        document.getElementById("sort-price").addEventListener("click", () => {
            userCart.sort((a, b) => parseFloat(a.price) - parseFloat(b.price)); 
            updateCartUI(); 
        });
    
        document.getElementById("sort-last-first").addEventListener("click", () => {
            userCart.sort((a, b) => parseFloat(b.price) - parseFloat(a.price)); 
            updateCartUI(); 
        });
    
        document.getElementById("sort-first-last").addEventListener("click", () => {
            userCart.sort((a, b) => a.title.localeCompare(b.title)); 
            updateCartUI();
        });
    };

    updateCartUI();

    cartContainer.addEventListener('click', (event) => {

        if (event.target.id === 'order-btn') {
            const index = event.target.getAttribute('data-index');  
            userCart.splice(index, 1);   
            localStorage.setItem(userCartKey, JSON.stringify(userCart));
            updateCartUI();
        }
    });

    const modal = document.getElementById('modal');
    const modalOverlay = document.getElementById('modalOverlay');
    const closeModalBtn = document.getElementById('closeModal');

    document.addEventListener('click', (event) => {
        if (event.target.id === 'buybtn') {
            if (userCart.length === 0) {
                alert('Ваша корзина пуста. Добавьте товары перед оформлением заказа.');
                return; 
            }
            modal.classList.add('show');
            modalOverlay.classList.add('show');
        
            modal.innerHTML = `
                <h3>Заполните форму</h3>
                <form id="login-form">
                    <input type="text" name="name" id="name-field" class="login-form-field" placeholder="ФИО">
                    <input type="text" name="phone" id="phone-field" class="login-form-field" placeholder="Номер телефона">
                    <input type="text" name="city" id="city-field" class="login-form-field" placeholder="Город">
                </form>
                <h4 id="total-price"></h4>
                <button id="send-btn">Отправить</button>
            `;
        
            const calculateTotalPrice = () => {
                const total = userCart.reduce((sum, item) => sum + parseFloat(item.price), 0);
                const totalPriceElement = document.getElementById('total-price');
                totalPriceElement.textContent = `Общая сумма: ${total.toFixed(2)} ₽`;
            };
            calculateTotalPrice();

            const sendButton = document.getElementById('send-btn');
            sendButton.addEventListener('click', () => {
                const name = document.getElementById('name-field').value;
                const phone = document.getElementById('phone-field').value;
                const city = document.getElementById('city-field').value;
            
                if (!name || !phone || !city) {
                    alert('Заполните все поля!');
                    return;
                }
                
            
                const total = userCart.reduce((sum, item) => sum + parseFloat(item.price), 0);
            
              
                const orderData = {
                    email: currentUser.email,
                    name,
                    phone,
                    city,
                    totalItems: userCart.length,
                    items: userCart.map(item => ({
                        title: item.title,
                        size: item.size  
                    })),
                    totalPrice: total.toFixed(2), 
                };
            
                
                const orders = JSON.parse(localStorage.getItem('adminOrders')) || [];
            
                orders.push(orderData);
            
                localStorage.setItem('adminOrders', JSON.stringify(orders));
            
                userCart = [];
                localStorage.setItem(userCartKey, JSON.stringify(userCart));
            
                updateCartUI();
            
                alert('Ваши данные успешно отправлены, скоро с вами свяжется менеджер.');
            
                modal.classList.remove('show');
                modalOverlay.classList.remove('show');
            });
            
        }
    });
       
    closeModalBtn.addEventListener('click', () => {
        modal.classList.remove('show');
        modalOverlay.classList.remove('show');
    });

    modalOverlay.addEventListener('click', () => {
        modal.classList.remove('show');
        modalOverlay.classList.remove('show');
    });
});
