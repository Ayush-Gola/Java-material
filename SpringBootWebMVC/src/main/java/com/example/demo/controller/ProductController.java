package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.bean.Product;

@Controller
public class ProductController {

    @GetMapping("/index")
    public String getHome() {
        return "index"; // index.html page
    }

    @GetMapping("/products")
    public String getProducts(Model model) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 999.99));
        products.add(new Product(2, "Smartphone", 499.99));
        products.add(new Product(3, "Table", 299.99));

        model.addAttribute("products", products);
        return "products"; // products.html page
    }
}
