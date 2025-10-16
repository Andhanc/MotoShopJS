let users = JSON.parse(localStorage.getItem('users')) || [];
let adminOrders = JSON.parse(localStorage.getItem('adminOrders')) || [];
let approvedItems = JSON.parse(localStorage.getItem('approvedItems')) || [];

function displayUsers(users) {
    const usersListElement = document.getElementById('usersList');
    usersListElement.innerHTML = ''; 

    users.forEach((user, userIndex) => {
        const userCard = document.createElement('div');
        userCard.classList.add('order-card');

        const userName = document.createElement('div');
        userName.classList.add('order-info');
        userName.innerHTML = `<span>Имя:</span> ${user.name}`;
        userCard.appendChild(userName);

        const userEmail = document.createElement('div');
        userEmail.classList.add('order-info');
        userEmail.innerHTML = `<span>Email:</span> ${user.email}`;
        userCard.appendChild(userEmail);

        const deleteUserBtn = document.createElement('button');
        deleteUserBtn.classList.add('delete-btn');
        deleteUserBtn.textContent = 'Удалить пользователя';
        deleteUserBtn.onclick = function() {
            deleteUser(userIndex);
        };
        userCard.appendChild(deleteUserBtn);

        usersListElement.appendChild(userCard);
    });
}

function displayOrders(adminOrders) {
    const ordersListElement = document.getElementById('adminOrdersList');
    ordersListElement.innerHTML = ''; 

    adminOrders.forEach((order, orderIndex) => {
        const orderCard = document.createElement('div');
        orderCard.classList.add('order-card');

        const orderHeader = document.createElement('h3');
        orderHeader.textContent = `Заказ ${orderIndex + 1}`;
        orderCard.appendChild(orderHeader);

        const orderCity = document.createElement('div');
        orderCity.classList.add('order-info');
        orderCity.innerHTML = `<span>Город:</span> ${order.city}`;
        orderCard.appendChild(orderCity);

        const orderEmail = document.createElement('div');
        orderEmail.classList.add('order-info');
        orderEmail.innerHTML = `<span>Email:</span> ${order.email}`;
        orderCard.appendChild(orderEmail);

        const orderName = document.createElement('div');
        orderName.classList.add('order-info');
        orderName.innerHTML = `<span>Имя:</span> ${order.name}`;
        orderCard.appendChild(orderName);

        const orderPhone = document.createElement('div');
        orderPhone.classList.add('order-info');
        orderPhone.innerHTML = `<span>Телефон:</span> ${order.phone}`;
        orderCard.appendChild(orderPhone);

        const orderTotalItems = document.createElement('div');
        orderTotalItems.classList.add('order-info');
        orderTotalItems.innerHTML = `<span>Всего товаров:</span> ${order.totalItems}`;
        orderCard.appendChild(orderTotalItems);

        const orderTotalPrice = document.createElement('div');
        orderTotalPrice.classList.add('order-info');
        orderTotalPrice.innerHTML = `<span>Сумма заказа:</span> ${order.totalPrice} ₽`;
        orderCard.appendChild(orderTotalPrice);

        const deleteOrderBtn = document.createElement('button');
        deleteOrderBtn.classList.add('delete-btn');
        deleteOrderBtn.textContent = 'Удалить заказ';
        deleteOrderBtn.onclick = function() {
            deleteOrder(orderIndex);
        };
        orderCard.appendChild(deleteOrderBtn);

        const itemsHeader = document.createElement('div');
        itemsHeader.classList.add('order-info');
        itemsHeader.innerHTML = `<span>Товары:</span>`;
        orderCard.appendChild(itemsHeader);

        order.items.forEach((item, itemIndex) => {
            const itemCard = document.createElement('div');
            itemCard.classList.add('item-info');

            const itemTitle = document.createElement('div');
            itemTitle.innerHTML = `<span>Название товара:</span> ${item.title}`;
            itemCard.appendChild(itemTitle);

            const itemSize = document.createElement('div');
            itemSize.innerHTML = `<span>Размер:</span> ${item.size}`;
            itemCard.appendChild(itemSize);

            const buttonsDiv = document.createElement('div');
            buttonsDiv.classList.add('buttons');

            const approveBtn = document.createElement('button');
            approveBtn.classList.add('approve-btn');
            approveBtn.textContent = 'Одобрить';
            approveBtn.onclick = function() {
                approveItem(item, orderIndex, itemIndex);
            };
            buttonsDiv.appendChild(approveBtn);

            const deleteItemBtn = document.createElement('button');
            deleteItemBtn.classList.add('delete-btn');
            deleteItemBtn.textContent = 'Удалить';
            deleteItemBtn.onclick = function() {
                deleteItem(orderIndex, itemIndex);
            };
            buttonsDiv.appendChild(deleteItemBtn);

            itemCard.appendChild(buttonsDiv);

            orderCard.appendChild(itemCard);
        });

        ordersListElement.appendChild(orderCard);
    });
}

function deleteUser(userIndex) {
    const user = users[userIndex];
    adminOrders = adminOrders.filter(order => order.email !== user.email);
    users.splice(userIndex, 1);
    localStorage.setItem('users', JSON.stringify(users)); 
    localStorage.setItem('adminOrders', JSON.stringify(adminOrders)); 
    displayUsers(users); 
    displayOrders(adminOrders); 
}

function deleteOrder(orderIndex) {
    adminOrders.splice(orderIndex, 1); 
    localStorage.setItem('adminOrders', JSON.stringify(adminOrders)); 
    displayOrders(adminOrders); 
}

function deleteItem(orderIndex, itemIndex) {
    adminOrders[orderIndex].items.splice(itemIndex, 1);
    adminOrders[orderIndex].totalItems--; 
    adminOrders[orderIndex].totalPrice -= adminOrders[orderIndex].items[itemIndex].price; 
    localStorage.setItem('adminOrders', JSON.stringify(adminOrders)); 
    displayOrders(adminOrders); 
}

function approveItem(item, orderIndex, itemIndex) {
    approvedItems.push(item);
    localStorage.setItem('approvedItems', JSON.stringify(approvedItems)); 
    const itemCard = document.getElementsByClassName('item-info')[itemIndex];
    itemCard.style.display = 'none'; 
    console.log('Товар одобрен!');
}

displayUsers(users);
displayOrders(adminOrders);