package com.foodretail.foodretail_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "admin")   // ✅ if your table is literally named "admin"
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")   // maps to id column
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;   // ✅ maps directly to DB "role" column
}
