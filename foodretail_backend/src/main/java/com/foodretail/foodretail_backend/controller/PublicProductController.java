package com.foodretail.foodretail_backend.controller;

import com.foodretail.foodretail_backend.model.Product;
import com.foodretail.foodretail_backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/products")  // 👈 public route for customers/guests
@RequiredArgsConstructor
public class PublicProductController {

    private final ProductService productService;

    // ✅ Fetch all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // ✅ Fetch products by category ID
    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategory(@PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }
}
