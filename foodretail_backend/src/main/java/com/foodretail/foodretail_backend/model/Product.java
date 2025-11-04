package com.foodretail.foodretail_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")   // ✅ matches my table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")   // ✅ maps to product_id
    private Long id;

    @Column(nullable = false)
    private String name;

    // If my table doesn’t have description, drop this
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Double price;

    @Column(name = "stock_quantity")
    private Integer stockQuantity;

    @Column(name = "image_product")
    private String imageUrl;

    // ✅ Many products → one category
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // ✅ Subcategory (optional for now, create SubCategory entity later)
    @Column(name = "sub_category_id")
    private Long subCategoryId;

    // ✅ Discount (optional for now, create Discount entity later)
    @Column(name = "discount_id")
    private Long discountId;
}
