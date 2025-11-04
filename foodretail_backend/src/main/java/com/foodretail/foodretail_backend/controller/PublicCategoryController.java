package com.foodretail.foodretail_backend.controller;

import com.foodretail.foodretail_backend.model.Category;
import com.foodretail.foodretail_backend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/categories")  // 👈 clear and intuitive route
@RequiredArgsConstructor
public class PublicCategoryController {

    private final CategoryService categoryService;

    // ✅ Accessible to everyone (customers + guests)
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }
}
