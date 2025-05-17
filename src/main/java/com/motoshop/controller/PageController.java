package com.motoshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.util.Collections;
import java.util.List;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/userpage")
    public String userpage() {
        return "userpage";
    }

    @GetMapping("/sell")
    public String sell() {
        return "sell";
    }

    @GetMapping("/helmet")
    public String helmetRedirect() {
        return "redirect:/helmet.html";
    }

    @GetMapping("/jacket")
    public String jacketRedirect() {
        return "redirect:/jacket.html";
    }

    @GetMapping("/trousers")
    public String trousersRedirect() {
        return "redirect:/trousers.html";
    }

    @GetMapping("/gloves")
    public String glovesRedirect() {
        return "redirect:/gloves.html";
    }

    @GetMapping("/balaclavas")
    public String balaclavasRedirect() {
        return "redirect:/balaclavas.html";
    }

    @GetMapping("/overalls")
    public String overallsRedirect() {
        return "redirect:/overalls.html";
    }

    @GetMapping("/shoe")
    public String shoeRedirect() {
        return "redirect:/shoe.html";
    }
} 