package com.motoshop.service;

import com.motoshop.model.User;
import com.motoshop.repository.UserRepository;
import com.motoshop.repository.CartRepository;
import com.motoshop.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, CartRepository cartRepository, OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        logger.info("Попытка найти пользователя по email: '{}'", email);
        try {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> {
                        logger.warn("Пользователь не найден: {}", email);
                        return new UsernameNotFoundException("Пользователь не найден: " + email);
                    });
            
            logger.info("Пользователь успешно найден: id={}, email={}, username={}", 
                user.getId(), user.getEmail(), user.getUsername());
            return user;
        } catch (Exception e) {
            logger.error("Ошибка при поиске пользователя: {}", e.getMessage());
            throw new UsernameNotFoundException("Ошибка при поиске пользователя", e);
        }
    }

    @Transactional
    public User registerUser(String email, String password, String username, String role) {
        logger.info("Начало регистрации пользователя: {}", email);
        try {
            if (userRepository.findByEmail(email).isPresent()) {
                logger.warn("Попытка регистрации с существующим email: {}", email);
                throw new RuntimeException("Пользователь с таким email уже существует");
            }
            if (userRepository.findByUsername(username).isPresent()) {
                logger.warn("Попытка регистрации с существующим username: {}", username);
                throw new RuntimeException("Пользователь с таким именем уже существует");
            }
            User user = new User();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            // Если это админ
            if ("admin@gmail.com".equals(email) && "admin".equals(password)) {
                user.setRole("ROLE_ADMIN");
            } else {
                user.setRole(role != null ? role : "ROLE_USER");
            }
            User savedUser = userRepository.save(user);
            logger.info("Пользователь успешно зарегистрирован: id={}, email={}", savedUser.getId(), savedUser.getEmail());
            return savedUser;
        } catch (Exception e) {
            logger.error("Ошибка при регистрации пользователя: {}", e.getMessage());
            throw new RuntimeException("Ошибка при регистрации пользователя", e);
        }
    }

    public Optional<User> getUserByEmail(String email) {
        logger.debug("Поиск пользователя по email: {}", email);
        return userRepository.findByEmail(email);
    }

    public boolean validateUser(String email, String password) {
        logger.info("Проверка учетных данных для пользователя: {}", email);
        try {
            Optional<User> user = userRepository.findByEmail(email);
            boolean isValid = user.map(u -> {
                boolean matches = passwordEncoder.matches(password, u.getPassword());
                logger.info("Результат проверки пароля для пользователя {}: {}", 
                    email, matches ? "совпадает" : "не совпадает");
                return matches;
            }).orElse(false);
            
            if (!isValid) {
                logger.warn("Неверные учетные данные для пользователя: {}", email);
            }
            return isValid;
        } catch (Exception e) {
            logger.error("Ошибка при проверке учетных данных: {}", e.getMessage());
            return false;
        }
    }

    public User findByUsername(String usernameOrEmail) {
        logger.debug("Поиск пользователя по username или email: {}", usernameOrEmail);
        return userRepository.findByUsername(usernameOrEmail)
                .orElseGet(() -> userRepository.findByEmail(usernameOrEmail)
                        .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден: " + usernameOrEmail)));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUserById(Long id) {
        // Удаляем связанные корзины
        cartRepository.deleteByUserId(id);
        // Удаляем связанные заказы
        orderRepository.deleteByUserId(id);
        // Удаляем пользователя
        userRepository.deleteById(id);
    }
} 