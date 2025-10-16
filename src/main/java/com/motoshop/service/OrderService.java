package com.motoshop.service;

import com.motoshop.model.Order;
import com.motoshop.model.OrderItem;
import com.motoshop.model.User;
import com.motoshop.repository.OrderRepository;
import com.motoshop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    public Order createOrder(Long userId, List<OrderItem> items, String shippingAddress, String paymentMethod) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Пользователь не найден");
        }

        Order order = new Order();
        order.setUser(userOpt.get());
        order.setOrderItems(items);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("NEW");
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(paymentMethod);

        double totalAmount = items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            throw new RuntimeException("Заказ не найден");
        }

        Order order = orderOpt.get();
        order.setStatus(status);
        return orderRepository.save(order);
    }

    // Заглушка для LocalStorage: метод ничего не делает, чтобы не было ошибки компиляции
    public void createOrder(Long userId, List<OrderItem> items, String fio, String phone, String city, Double totalAmount) {
        // Заказы сохраняются только в LocalStorage на фронте
        System.out.println("Заказ сохранён в LocalStorage (userId=" + userId + ", fio=" + fio + ", phone=" + phone + ", city=" + city + ", сумма=" + totalAmount + ")");
    }
} 