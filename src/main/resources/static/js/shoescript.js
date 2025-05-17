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
                     style="width: 48px; height: 48px; position: relative; margin-bottom: 75px;  left: 45px;">
            </a>
            <button id="logout-button" style="position: relative; bottom: 60px; left: 120px;">
                Выйти
            </button>
        `;

       
        const logoutButton = document.getElementById('logout-button');
        logoutButton.addEventListener('click', () => {
            localStorage.removeItem('currentUser'); 
            loginButton.style.display = 'block';
            userInfoContainer.innerHTML = ''; 
            alert('Вы успешно вышли из системы!');
        });
    } else {
        console.log('Пользователь не авторизован');
    }

 
    loginButton.addEventListener('click', (e) => {
        e.preventDefault();
        window.location.href = 'login.html';
    });
});

async function fetchProducts() {
    try {
        const response = await fetch('product.json'); 
        if (!response.ok) {
            throw new Error(`HTTP error! Status: ${response.status}`);
        }

        const data = await response.json(); 
        const shoes = data.shoe; 
        const firsthelmet = [shoes[0]];
        const secondhelmet = [shoes[1]];
        const thirdhelmet = [shoes[2]];
        const fourthhelmet = [shoes[3]];
        const fifthhelmet = [shoes[4]];
        const sixthhelmet = [shoes[5]];
        const seventhhelmet = [shoes[6]];
        const eighthhelmet = [shoes[7]];

        renderProductsFirst(firsthelmet); 
        renderProductsSecond(secondhelmet); 
        renderProductsThird(thirdhelmet); 
        renderProductsFourth(fourthhelmet); 
        renderProductsFifth(fifthhelmet); 
        renderProductsSixth(sixthhelmet); 
        renderProductsSeventh(seventhhelmet); 
        renderProductsEighth(eighthhelmet);
       

      

        addModalFunctionality(); 
    } catch (error) {
        console.error('Error fetching the products:', error);
    }
}

/* function renderCharacteristics(products){
    const characteristics = document.getElementById('characteristics')
    characteristics.innerHTML = products.map(product => `
        <p>${product.helmet_brand_name}</p>
   `).join('');
}
 */

function renderProductsFirst(products) {
    const productList = document.getElementById('product-first');
    if (!productList) {
        console.error('Element with id "product-first" not found!');
        return;
    }
    productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
    `).join('');
}

    function renderProductsSecond(products) {
        const productList = document.getElementById('product-second');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsThird(products) {
        const productList = document.getElementById('product-third');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsFourth(products) {
        const productList = document.getElementById('product-fourth');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsFifth(products) {
        const productList = document.getElementById('product-fifth');            
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsSixth(products) {
        const productList = document.getElementById('product-sixth');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsSeventh(products) {
        const productList = document.getElementById('product-seventh');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
         <div class="product">
            <img src="${product.image}" alt="${product.shoe_model}">
            <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
            <h3>${product.shoe_price} руб.</h3>
            <hr>
            <button class="quick-view-btn" 
            data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                data-image="${product.image}" 
                data-price="${product.shoe_price} руб.">
                Быстрый просмотр
            </button>
        </div>
        `).join('');
    }

    function renderProductsEighth(products) {
        const productList = document.getElementById('product-eighth');
        if (!productList) {
            console.error('Element with id "product-first" not found!');
            return;
        }
        productList.innerHTML = products.map(product => `
             <div class="product">
                <img src="${product.image}" alt="${product.shoe_model}">
                <p> Мотоботы ${product.shoe_brand_name} ${product.shoe_model}</p>
                <h3>${product.shoe_price} руб.</h3>
                <hr>
                <button class="quick-view-btn" 
                data-title="Мотоботы ${product.shoe_brand_name} ${product.shoe_model}" 
                    data-image="${product.image}" 
                    data-price="${product.shoe_price} руб.">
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
    
        quickViewButtons.forEach(button => {
            button.addEventListener('click', () => {
                const image = button.getAttribute('data-image');
                const title = button.getAttribute('data-title');
                const description = button.getAttribute('data-description');
                const price = button.getAttribute('data-price');
    
                
                modalImage.src = image;
                modalTitle.innerText = title;
                modalDescription.innerText = description;
                modalPrice.innerText = price;
    
                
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
    const fifthBtn = document.getElementById('fifth-btn');
    const sixthBtn = document.getElementById('sixth-btn');
    const seventhBtn = document.getElementById('seventh-btn');
    const eighthBtn = document.getElementById('eigth-btn'); 
    
  
    function resetActiveButtons() {
        firstBtn.classList.remove('active');
        secondBtn.classList.remove('active');
        thirdBtn.classList.remove('active');
        fourthBtn.classList.remove('active');
        fifthBtn.classList.remove('active');
        sixthBtn.classList.remove('active');
        seventhBtn.classList.remove('active');
        eighthBtn.classList.remove('active'); 
    }
    
    document.addEventListener('DOMContentLoaded', () => {
        const addToCartBtn = document.getElementById('add-to-cart-btn');
        const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    
        if (!currentUser) {
            alert('Вы должны быть авторизованы, чтобы добавлять товары в корзину.');
            return;
        }
    
        const userCartKey = `cart_user_${currentUser.email}`;

        let selectedSize = ''; 
        
        document.getElementById('first-btn').addEventListener('click', () => {
            selectedSize = '38';
            highlightSizeButton('first-btn');
        });
    
        document.getElementById('second-btn').addEventListener('click', () => {
            selectedSize = '39';
            highlightSizeButton('second-btn');
        });
    
        document.getElementById('third-btn').addEventListener('click', () => {
            selectedSize = '40';
            highlightSizeButton('third-btn');
        });
    
        document.getElementById('fourth-btn').addEventListener('click', () => {
            selectedSize = '41';
            highlightSizeButton('fourth-btn');
        });

        document.getElementById('fifth-btn').addEventListener('click', () => {
            selectedSize = '42';
            highlightSizeButton('fifth-btn');
        });

        document.getElementById('sixth-btn').addEventListener('click', () => {
            selectedSize = '43';
            highlightSizeButton('sixth-btn');
        });
    
        document.getElementById('seventh-btn').addEventListener('click', () => {
            selectedSize = '44';
            highlightSizeButton('seventh-btn');
        });

        document.getElementById('eigth-btn').addEventListener('click', () => {
            selectedSize = '45';
            highlightSizeButton('eigth-btn');
        });
    
        function highlightSizeButton(buttonId) {
            const buttons = document.querySelectorAll('.size button');
            buttons.forEach(button => {
                button.classList.remove('selected');
            });
            document.getElementById(buttonId).classList.add('selected');
        }
    
        addToCartBtn.addEventListener('click', () => {
            let userCart = JSON.parse(localStorage.getItem(userCartKey)) || [];
            console.log('Текущая корзина пользователя:', userCart);
    
            const productData = {
                image: document.getElementById('modal-image').src,
                title: document.getElementById('modal-title').innerText,
                description: document.getElementById('modal-description').innerText,
                price: document.getElementById('modal-price').innerText,
                size: selectedSize 
            };
    
            userCart.push(productData);
    
            localStorage.setItem(userCartKey, JSON.stringify(userCart));
            console.log('Обновлённая корзина пользователя:', userCart);
    
            alert('Товар добавлен в корзину!');
        });
    });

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

    sixthBtn.addEventListener('click', () => {
        resetActiveButtons();
        sixthBtn.classList.add('active');
    });

    seventhBtn.addEventListener('click', () => {
        resetActiveButtons();
        seventhBtn.classList.add('active');
    });

    eighthBtn.addEventListener('click', () => {
        resetActiveButtons();
        eighthBtn.classList.add('active');
    });


    fetchProducts(); 



