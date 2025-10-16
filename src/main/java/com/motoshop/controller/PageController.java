package com.motoshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.util.Collections;
import java.util.List;
import java.security.Principal;
import com.motoshop.service.TrouserService;
import org.springframework.beans.factory.annotation.Autowired;
import com.motoshop.service.HelmetService;
import com.motoshop.service.JacketService;
import com.motoshop.service.ShoeService;
import com.motoshop.service.GloveService;
import com.motoshop.service.BalaclavaService;
import com.motoshop.service.OverallsService;
import org.springframework.security.core.Authentication;
import com.motoshop.service.UserService;
import com.motoshop.service.CartService;
import com.motoshop.model.User;
import com.motoshop.model.Cart;
import com.motoshop.model.CartItem;
import com.motoshop.model.Helmet;
import com.motoshop.model.Jacket;
import com.motoshop.model.Trouser;
import com.motoshop.model.Shoe;
import com.motoshop.model.Glove;
import com.motoshop.model.Balaclava;
import com.motoshop.model.Overall;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

@Controller
public class PageController {

    @Autowired
    private TrouserService trouserService;

    @Autowired
    private HelmetService helmetService;

    @Autowired
    private JacketService jacketService;

    @Autowired
    private ShoeService shoeService;

    @Autowired
    private GloveService gloveService;

    @Autowired
    private BalaclavaService balaclavaService;

    @Autowired
    private OverallsService overallsService;

    @Autowired
    private UserService userService;

    @Autowired
    private CartService cartService;

    @GetMapping("/")
    public String index(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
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

    @GetMapping("/sell")
    public String sell() {
        return "sell";
    }

    @GetMapping("/helmet")
    public String helmetPage(Model model) {
        model.addAttribute("helmets", helmetService.getAllHelmets());
        return "helmet";
    }

    @GetMapping("/jacket")
    public String jacketPage(Model model) {
        model.addAttribute("jackets", jacketService.getAllJackets());
        return "jacket";
    }

    @GetMapping("/trousers")
    public String trousersPage(Model model) {
        model.addAttribute("trousers", trouserService.getAllTrousers());
        return "trousers";
    }

    @GetMapping("/gloves")
    public String glovesPage(Model model) {
        model.addAttribute("gloves", gloveService.getAllGloves());
        return "gloves";
    }

    @GetMapping("/balaclavas")
    public String balaclavasPage(Model model) {
        model.addAttribute("balaclavas", balaclavaService.getAllBalaclavas());
        return "balaclavas";
    }

    @GetMapping("/overalls")
    public String overallsPage(Model model) {
        model.addAttribute("overalls", overallsService.getAllOveralls());
        return "overalls";
    }

    @GetMapping("/shoe")
    public String shoePage(Model model) {
        model.addAttribute("shoes", shoeService.getAllShoes());
        return "shoe";
    }

    @GetMapping("/userpage")
    public String userPage(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userService.findByUsername(authentication.getName());
            if (user == null) {
                model.addAttribute("error", "Пользователь не найден");
                return "userpage";
            }
            model.addAttribute("user", user);
            Cart cart;
            try {
                cart = cartService.getOrCreateCart(user.getId());
            } catch (Exception e) {
                cart = new Cart();
                cart.setCartItems(new java.util.ArrayList<>());
                cart.setTotalAmount(0.0);
            }
            // Формируем DTO для корзины
            java.util.List<Map<String, Object>> cartItemsDto = new ArrayList<>();
            for (CartItem item : cart.getCartItems()) {
                Map<String, Object> dto = new HashMap<>();
                dto.put("category", item.getCategory());
                dto.put("productId", item.getProductId());
                dto.put("price", item.getPrice());
                dto.put("quantity", item.getQuantity());
                // Поиск товара по категории
                switch (item.getCategory()) {
                    case "helmet":
                        Helmet helmet = helmetService.getHelmetById(item.getProductId().intValue());
                        if (helmet != null) {
                            dto.put("brand", helmet.getBrand());
                            dto.put("model", helmet.getModel());
                            dto.put("size", helmet.getSize());
                        }
                        break;
                    case "jacket":
                        Jacket jacket = jacketService.getJacketById(item.getProductId().intValue()).orElse(null);
                        if (jacket != null) {
                            dto.put("brand", jacket.getBrand());
                            dto.put("model", jacket.getModel());
                            dto.put("size", jacket.getSize());
                        }
                        break;
                    case "trousers":
                        Trouser trouser = trouserService.getTrouserById(item.getProductId().intValue()).orElse(null);
                        if (trouser != null) {
                            dto.put("brand", trouser.getBrand());
                            dto.put("model", trouser.getModel());
                            dto.put("size", trouser.getSize());
                        }
                        break;
                    case "shoes":
                        Shoe shoe = shoeService.getShoeById(item.getProductId().intValue()).orElse(null);
                        if (shoe != null) {
                            dto.put("brand", shoe.getBrand());
                            dto.put("model", shoe.getModel());
                            dto.put("size", shoe.getSize());
                        }
                        break;
                    case "gloves":
                        Glove glove = gloveService.getGloveById(item.getProductId().intValue()).orElse(null);
                        if (glove != null) {
                            dto.put("brand", glove.getBrand());
                            dto.put("model", glove.getModel());
                            dto.put("size", glove.getSize());
                        }
                        break;
                    case "balaclavas":
                        Balaclava balaclava = balaclavaService.getBalaclavaById(item.getProductId().intValue()).orElse(null);
                        if (balaclava != null) {
                            dto.put("brand", balaclava.getBrand());
                            dto.put("model", balaclava.getModel());
                            dto.put("size", balaclava.getSize());
                        }
                        break;
                    case "overalls":
                    case "overall":
                        Overall overall = overallsService.getOverallById(item.getProductId().intValue()).orElse(null);
                        if (overall != null) {
                            dto.put("brand", overall.getBrand());
                            dto.put("model", overall.getModel());
                            dto.put("size", overall.getSize());
                        }
                        break;
                }
                cartItemsDto.add(dto);
            }
            model.addAttribute("cartItems", cartItemsDto);
            model.addAttribute("cart", cart);
            return "userpage";
        }
        return "redirect:/login";
    }
} 