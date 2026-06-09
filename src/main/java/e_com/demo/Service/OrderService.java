package e_com.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import e_com.demo.Entity.Order;
import e_com.demo.Entity.User;
import e_com.demo.Repository.OrderRepository;
import e_com.demo.Repository.UserRepository;

import java.time.LocalDateTime;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    public Order createOrder(Order order) {
        // Set creation timestamp
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now());
        }

        // Default status if not set
        if (order.getStatus() == null) {
            order.setStatus("PAID");
        }

        // Save order first
        Order savedOrder = orderRepository.save(order);

        // If order is PAID or POINTS (successful), update user points
        if ("PAID".equals(order.getStatus()) || "POINTS".equals(order.getStatus())) {
            Integer subtotal = order.getSubtotal() != null ? order.getSubtotal().intValue() : 0;
            Integer pointsEarned = subtotal; // 1 point per $1 spent

            // Update user points
            User user = userRepository.findById(order.getUserId()).orElse(null);
            if (user != null) {
                Integer currentPoints = user.getPoints() != null ? user.getPoints() : 0;

                // Subtract points used (if any) and add earned points
                Integer pointsUsed = 0;
                if (order.getDiscounts() != null) {
                    // Parse discounts JSON to extract points used
                    try {
                        com.fasterxml.jackson.databind.JsonNode discountsNode =
                            new com.fasterxml.jackson.databind.ObjectMapper()
                                .readTree(order.getDiscounts());
                        if (discountsNode.has("points") && discountsNode.get("points").has("pointsUsed")) {
                            pointsUsed = discountsNode.get("points").get("pointsUsed").asInt();
                        }
                    } catch (Exception e) {
                        // Ignore JSON parse errors
                    }
                }

                Integer newPoints = currentPoints - pointsUsed + pointsEarned;
                user.setPoints(newPoints);
                userRepository.save(user);
            }

            // Set points earned on order
            order.setPointsEarned(pointsEarned);
        }

        return savedOrder;
    }

    public java.util.List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
