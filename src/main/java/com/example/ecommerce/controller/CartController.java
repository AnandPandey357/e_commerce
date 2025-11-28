package com.example.ecommerce.controller;

import com.example.ecommerce.dto.AddToCartRequest;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public ResponseEntity<Cart> getCart(Authentication auth) {
        return ResponseEntity.ok(cartService.getOrCreateCart(auth.getName()));
    }

    @PostMapping
    public ResponseEntity<Cart> addToCart(@RequestBody AddToCartRequest req, Authentication auth) {
        Cart cart = cartService.addToCart(auth.getName(), req.getProductId(), req.getQuantity());
        return ResponseEntity.ok(cart);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Cart> updateCartItem(@PathVariable Long productId, @RequestParam Integer quantity, Authentication auth) {
        Cart cart = cartService.updateCartItem(auth.getName(), productId, quantity);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping
    public ResponseEntity<?> clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return ResponseEntity.ok("Cart cleared");
    }
}
