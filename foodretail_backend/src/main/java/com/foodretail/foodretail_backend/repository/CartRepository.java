package com.foodretail.foodretail_backend.repository;

import com.foodretail.foodretail_backend.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCustomerId(Long customerId);
    List<CartItem> findBySessionId(String sessionId);
    void deleteByCustomerId(Long customerId);
    void deleteBySessionId(String sessionId);
}
