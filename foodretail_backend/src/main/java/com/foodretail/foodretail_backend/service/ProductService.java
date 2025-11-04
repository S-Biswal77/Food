package com.foodretail.foodretail_backend.service;

import com.foodretail.foodretail_backend.model.Product;
import com.foodretail.foodretail_backend.model.Category;
import com.foodretail.foodretail_backend.repository.ProductRepository;
import com.foodretail.foodretail_backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;  // ✅ add this

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    

    public Product createProduct(Product product) {
        // ✅ Fix: Reattach existing category before saving
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            Category existingCategory = categoryRepository.findById(product.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(existingCategory);
        }

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedProduct.getName());
                    existing.setDescription(updatedProduct.getDescription());
                    existing.setPrice(updatedProduct.getPrice());
                    existing.setImageUrl(updatedProduct.getImageUrl());
                    existing.setStockQuantity(updatedProduct.getStockQuantity());
                    existing.setSubCategoryId(updatedProduct.getSubCategoryId());
                    existing.setDiscountId(updatedProduct.getDiscountId());

                    // ✅ Safe category linking for updates too
                    if (updatedProduct.getCategory() != null && updatedProduct.getCategory().getId() != null) {
                        Category existingCategory = categoryRepository.findById(updatedProduct.getCategory().getId())
                                .orElseThrow(() -> new RuntimeException("Category not found"));
                        existing.setCategory(existingCategory);
                    }

                    return productRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id " + id);
        }
        productRepository.deleteById(id);
    }
}
