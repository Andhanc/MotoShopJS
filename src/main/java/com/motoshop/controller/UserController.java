package com.motoshop.controller;

import com.motoshop.model.User;
import com.motoshop.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam("email") String email,
                             @RequestParam("username") String username,
                             @RequestParam("password") String password,
                             @RequestParam("repeatpassword") String repeatPassword,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        try {
            logger.info("Начало регистрации пользователя: {}", email);
            
            if (!password.equals(repeatPassword)) {
                logger.warn("Пароли не совпадают для пользователя: {}", email);
                model.addAttribute("error", "Пароли не совпадают");
                return "register";
            }
            
            User user = new User();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(password);
            
            userService.registerUser(user);
            logger.info("Пользователь успешно зарегистрирован: {}", email);
            UserDetails userDetails = userService.loadUserByUsername(email);
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
            );
            SecurityContextHolder.getContext().setAuthentication(auth);
            return "redirect:/";
        } catch (RuntimeException e) {
            logger.error("Ошибка при регистрации пользователя: {}", e.getMessage(), e);
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/api/users/{username}")
    public ResponseEntity<?> getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
} 