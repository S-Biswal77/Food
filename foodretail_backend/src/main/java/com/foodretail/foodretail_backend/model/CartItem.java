package com.foodretail.foodretail_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId; // maps to customers table
    private String sessionId;

    
    private Long productId;  // maps to products table
    private String productName;
    private Double price;
    private Integer quantity;

    @Column(name = "image_url")
    private String imageUrl;

    private String categoryName; // optional convenience field
}
