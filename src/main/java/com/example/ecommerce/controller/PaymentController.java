package com.example.ecommerce.controller;

import com.example.ecommerce.model.OrderStatus;
import com.example.ecommerce.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final OrderService orderService;

    public PaymentController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/process")
    public ResponseEntity<?> processPayment(@RequestBody Map<String, Object> request) {
        Long orderId = Long.valueOf(request.get("orderId").toString());
        // Mock payment logic - could use paymentMethod for different processing
        boolean paymentSuccess = Math.random() > 0.1; // 90% success rate

        if (paymentSuccess) {
            orderService.updateOrderStatus(orderId, OrderStatus.PAID);
            return ResponseEntity.ok(Map.of("status", "success", "message", "Payment processed successfully"));
        } else {
            orderService.updateOrderStatus(orderId, OrderStatus.FAILED);
            return ResponseEntity.status(400).body(Map.of("status", "failed", "message", "Payment failed"));
        }
    }
}
