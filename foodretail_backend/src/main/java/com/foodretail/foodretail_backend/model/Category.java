package com.foodretail.foodretail_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")   // ✅ maps to DB column
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "image")        // ✅ maps "image" column to "imageUrl" field
    private String imageUrl;
}
