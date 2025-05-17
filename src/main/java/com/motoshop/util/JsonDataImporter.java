package com.motoshop.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.motoshop.model.Product;
import com.motoshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@Component
public class JsonDataImporter implements CommandLineRunner {
    private final ProductService productService;
    private final Gson gson;

    @Autowired
    public JsonDataImporter(ProductService productService) {
        this.productService = productService;
        this.gson = new GsonBuilder()
                .setLenient()
                .create();
    }

    @Override
    public void run(String... args) {
        try {
            importProducts();
        } catch (IOException e) {
            System.err.println("Ошибка при импорте продуктов: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void importProducts() throws IOException {
        ClassPathResource resource = new ClassPathResource("product.json");
        try (Reader reader = new InputStreamReader(resource.getInputStream(), "UTF-8")) {
            Type productListType = new TypeToken<List<Product>>(){}.getType();
            List<Product> products = gson.fromJson(reader, productListType);
            
            if (products == null) {
                products = new ArrayList<>();
            }
            
            for (Product product : products) {
                try {
                    if (product != null && product.getName() != null) {
                        productService.saveProduct(product);
                        System.out.println("Импортирован продукт: " + product.getName());
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка при импорте продукта: " + (product != null ? product.getName() : "неизвестный продукт"));
                    e.printStackTrace();
                }
            }
            
            if (!products.isEmpty()) {
                System.out.println("Импорт продуктов завершен успешно");
            } else {
                System.err.println("Не удалось прочитать список продуктов из JSON");
            }
        }
    }
} 