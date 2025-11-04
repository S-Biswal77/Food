package com.foodretail.foodretail_backend.service;

import com.foodretail.foodretail_backend.model.CartItem;
import com.foodretail.foodretail_backend.repository.CartRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;

    public List<CartItem> getCartItems(Long customerId, String sessionId) {
        if (customerId != null) {
            return cartRepository.findByCustomerId(customerId);
        } else if (sessionId != null && !sessionId.isEmpty()) {
            return cartRepository.findBySessionId(sessionId);
        }
        throw new IllegalArgumentException("Either customerId or sessionId must be provided");
    }

    public CartItem addToCart(CartItem item) {
        return cartRepository.save(item);
    }

    public CartItem updateQuantity(Long id, Integer quantity) {
        CartItem item = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        item.setQuantity(quantity);
        return cartRepository.save(item);
    }

    public void removeFromCart(Long id) {
        cartRepository.deleteById(id);
    }
    @Transactional
    public void clearCart(Long customerId, String sessionId) {
        if (customerId != null) cartRepository.deleteByCustomerId(customerId);
        else if (sessionId != null) cartRepository.deleteBySessionId(sessionId);
    }
}
