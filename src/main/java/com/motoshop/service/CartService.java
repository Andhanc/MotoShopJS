package com.motoshop.service;

import com.motoshop.model.Cart;
import com.motoshop.model.CartItem;
import com.motoshop.model.Product;
import com.motoshop.model.User;
import com.motoshop.model.Trouser;
import com.motoshop.model.Helmet;
import com.motoshop.model.Jacket;
import com.motoshop.model.Shoe;
import com.motoshop.model.Glove;
import com.motoshop.model.Balaclava;
import com.motoshop.model.Overall;
import com.motoshop.repository.CartRepository;
import com.motoshop.repository.ProductRepository;
import com.motoshop.repository.UserRepository;
import com.motoshop.service.TrouserService;
import com.motoshop.service.HelmetService;
import com.motoshop.service.JacketService;
import com.motoshop.service.ShoeService;
import com.motoshop.service.GloveService;
import com.motoshop.service.BalaclavaService;
import com.motoshop.service.OverallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hibernate.Hibernate;
import java.util.Optional;

@Service
@Transactional
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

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
    private OverallService overallService;

    public Cart getOrCreateCart(Long userId) {
        Optional<Cart> cartOpt = cartRepository.findByUserId(userId);
        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();
            Hibernate.initialize(cart.getCartItems());
            return cart;
        }

        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Пользователь не найден");
        }

        Cart cart = new Cart();
        cart.setUser(userOpt.get());
        cart.setTotalAmount(0.0);
        cart.setCartItems(new java.util.ArrayList<>());
        return cartRepository.save(cart);
    }

    public Cart addToCart(Long userId, Long productId, Integer quantity, String category) {
        // 1. Проверяем, есть ли товар в products
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isEmpty()) {
            // 2. Если нет — ищем товар в нужной таблице по категории и создаём Product
            Product product = new Product();
            product.setId(productId); // id должен совпадать с id из категории
            switch (category) {
                case "trousers":
                    Trouser trouser = trouserService.getTrouserById(productId.intValue()).orElse(null);
                    if (trouser != null) {
                        product.setName(trouser.getBrand() + " " + trouser.getModel());
                        product.setPrice(trouser.getPrice() != null ? trouser.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "helmet":
                    Helmet helmet = helmetService.getHelmetById(productId.intValue());
                    if (helmet != null) {
                        product.setName(helmet.getBrand() + " " + helmet.getModel());
                        product.setPrice(helmet.getPrice() != null ? helmet.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "jacket":
                    Jacket jacket = jacketService.getJacketById(productId.intValue()).orElse(null);
                    if (jacket != null) {
                        product.setName(jacket.getBrand() + " " + jacket.getModel());
                        product.setPrice(jacket.getPrice() != null ? jacket.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "shoes":
                    Shoe shoe = shoeService.getShoeById(productId.intValue()).orElse(null);
                    if (shoe != null) {
                        product.setName(shoe.getBrand() + " " + shoe.getModel());
                        product.setPrice(shoe.getPrice() != null ? shoe.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "gloves":
                    Glove glove = gloveService.getGloveById(productId.intValue()).orElse(null);
                    if (glove != null) {
                        product.setName(glove.getBrand() + " " + glove.getModel());
                        product.setPrice(glove.getPrice() != null ? glove.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "balaclavas":
                    Balaclava balaclava = balaclavaService.getBalaclavaById(productId.intValue()).orElse(null);
                    if (balaclava != null) {
                        product.setName(balaclava.getBrand() + " " + balaclava.getModel());
                        product.setPrice(balaclava.getPrice() != null ? balaclava.getPrice().doubleValue() : 0.0);
                    }
                    break;
                case "overalls":
                case "overall":
                    Overall overall = overallService.getOverallById(productId.intValue()).orElse(null);
                    if (overall != null) {
                        product.setName(overall.getBrand() + " " + overall.getModel());
                        product.setPrice(overall.getPrice() != null ? overall.getPrice().doubleValue() : 0.0);
                    }
                    break;
                default:
                    throw new RuntimeException("Неизвестная категория товара");
            }
            productRepository.save(product);
        }

        // Дальше — как было!
        Cart cart = getOrCreateCart(userId);
        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setProductId(productId);
        cartItem.setCategory(category);
        cartItem.setQuantity(quantity);

        Double price = 0.0;
        switch (category) {
            case "trousers":
                Trouser trouser = trouserService.getTrouserById(productId.intValue()).orElse(null);
                price = trouser != null ? Double.valueOf(trouser.getPrice()) : 0.0;
                break;
            case "helmet":
                Helmet helmet = helmetService.getHelmetById(productId.intValue());
                price = helmet != null ? Double.valueOf(helmet.getPrice()) : 0.0;
                break;
            case "jacket":
                Jacket jacket = jacketService.getJacketById(productId.intValue()).orElse(null);
                price = jacket != null ? Double.valueOf(jacket.getPrice()) : 0.0;
                break;
            case "shoes":
                Shoe shoe = shoeService.getShoeById(productId.intValue()).orElse(null);
                price = shoe != null ? Double.valueOf(shoe.getPrice()) : 0.0;
                break;
            case "gloves":
                Glove glove = gloveService.getGloveById(productId.intValue()).orElse(null);
                price = glove != null ? Double.valueOf(glove.getPrice()) : 0.0;
                break;
            case "balaclavas":
                Balaclava balaclava = balaclavaService.getBalaclavaById(productId.intValue()).orElse(null);
                price = balaclava != null ? Double.valueOf(balaclava.getPrice()) : 0.0;
                break;
            case "overalls":
            case "overall":
                Overall overall = overallService.getOverallById(productId.intValue()).orElse(null);
                price = overall != null ? Double.valueOf(overall.getPrice()) : 0.0;
                break;
            default:
                throw new RuntimeException("Неизвестная категория товара");
        }
        cartItem.setPrice(price);
        cart.getCartItems().add(cartItem);
        updateCartTotal(cart);
        return cartRepository.save(cart);
    }

    public Cart removeFromCart(Long userId, Long productId) {
        Cart cart = getOrCreateCart(userId);
        cart.getCartItems().removeIf(item -> item.getProductId().equals(productId));
        updateCartTotal(cart);
        return cartRepository.save(cart);
    }

    public Cart updateCartItemQuantity(Long userId, Long productId, Integer quantity) {
        Cart cart = getOrCreateCart(userId);
        cart.getCartItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst()
                .ifPresent(item -> {
                    item.setQuantity(quantity);
                    updateCartTotal(cart);
                });
        return cartRepository.save(cart);
    }

    private void updateCartTotal(Cart cart) {
        double total = cart.getCartItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        cart.setTotalAmount(total);
    }

    public Cart clearCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        cart.getCartItems().clear();
        updateCartTotal(cart);
        return cartRepository.save(cart);
    }
} 