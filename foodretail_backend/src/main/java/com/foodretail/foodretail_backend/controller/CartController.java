package com.foodretail.foodretail_backend.controller;

import com.foodretail.foodretail_backend.model.CartItem;
import com.foodretail.foodretail_backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CartController {
    private final CartService cartService;

    // Fetch cart items (customer or guest)
    @GetMapping
    public List<CartItem> getCartItems(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) String sessionId) {
        return cartService.getCartItems(customerId, sessionId);
    }

    // Add item
    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartItem item) {
        return cartService.addToCart(item);
    }

    // Update quantity
    @PutMapping("/update/{id}")
    public CartItem updateQuantity(@PathVariable Long id, @RequestParam Integer quantity) {
        return cartService.updateQuantity(id, quantity);
    }

    // Remove item
    @DeleteMapping("/remove/{id}")
    public void removeItem(@PathVariable Long id) {
        cartService.removeFromCart(id);
    }

    // Clear cart
    @DeleteMapping("/clear")
    public void clearCart(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) String sessionId) {
        cartService.clearCart(customerId, sessionId);
    }
}

