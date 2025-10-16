package com.motoshop.controller;

import com.motoshop.model.User;
import com.motoshop.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public UserController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email,
                             @RequestParam String password,
                             @RequestParam String username,
                             @RequestParam(required = false, defaultValue = "ROLE_USER") String role,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        logger.info("Начало регистрации пользователя: {}", email);
        
        try {
            User user = userService.registerUser(email, password, username, role);
            logger.info("Пользователь успешно зарегистрирован: {}", email);
            
            // Автоматическая аутентификация после регистрации
            try {
                UserDetails userDetails = userService.loadUserByUsername(email);
                Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.info("Пользователь успешно аутентифицирован после регистрации: {}", email);
            } catch (Exception e) {
                logger.error("Ошибка при автоматической аутентификации после регистрации: {}", e.getMessage());
            }
            
            redirectAttributes.addFlashAttribute("successMessage", "Регистрация успешно завершена!");
            return "redirect:/";
        } catch (Exception e) {
            logger.error("Ошибка при регистрации пользователя: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @PostMapping("/logout")
    public String logout() {
        SecurityContextHolder.clearContext();
        return "redirect:/";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "auth/admin";
    }

    @PostMapping("/admin/delete/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "ok";
    }

    // @GetMapping("/api/users/{username}")
    // public ResponseEntity<?> getUserByUsername(@PathVariable String username) {
    //     return userService.getUserByUsername(username)
    //             .map(ResponseEntity::ok)
    //             .orElse(ResponseEntity.notFound().build());
    // }
} 