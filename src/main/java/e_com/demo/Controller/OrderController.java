package e_com.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import e_com.demo.Entity.Order;
import e_com.demo.Service.OrderService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ecom")
@CrossOrigin(origins = "*")  // Allow all origins temporarily
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        // Set creation timestamp if not set
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(java.time.LocalDateTime.now());
        }
        return orderService.createOrder(order);
    }

    @GetMapping("/orders/user/{userId}")
    public ResponseEntity<?> getOrdersByUserId(@PathVariable Long userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }

    // Stripe payment intent endpoint - returns simulated client secret for demo
    @PostMapping("/orders/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@RequestBody Map<String, Object> request) {
        try {
            Long amountCents = (Long) request.get("amount");
            String currency = (String) request.getOrDefault("currency", "usd");

            // For demo, return a test client secret or simulation
            // In production, you would integrate with Stripe SDK:
            // PaymentIntent intent = PaymentIntent.create(...);
            // return ResponseEntity.ok(Map.of("clientSecret", intent.getClientSecret()));

            // Simulated response for demo/testing
            Map<String, Object> response = new java.util.HashMap<>();
            response.put("clientSecret", "pi_1234567890_secret_abcdefghijklmnop"); // Fake secret
            response.put("amount", amountCents);
            response.put("currency", currency);
            response.put("status", "succeeded"); // Auto-succeed for demo

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                .body(Map.of("error", "Failed to create payment intent: " + e.getMessage()));
        }
    }
}
