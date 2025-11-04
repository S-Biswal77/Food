package com.foodretail.foodretail_backend.repository;

import com.foodretail.foodretail_backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
