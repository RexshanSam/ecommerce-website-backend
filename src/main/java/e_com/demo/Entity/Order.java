package e_com.demo.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String userEmail;

    // Full order items as JSON string (array of items)
    @Lob
    private String items; // JSON: [{productId, title, price, quantity, image}, ...]

    // Shipping address as JSON
    @Lob
    private String shippingAddress; // JSON: {fullName, address1, address2, city, state, zip, phone}

    // Financials
    private Double subtotal;
    private Double shipping;
    private Double tax;
    private Double total;

    // Payment details
    private String paymentMethod; // CARD, GPAY, PHONEPE, NAVI, POINTS, COMBINED
    @Lob
    private String paymentDetails; // JSON: {upiId, app, paymentIntentId, cardLast4, pointsUsed, ...}

    // Discounts
    @Lob
    private String discounts; // JSON: {coupon: {code, type, value, amount}, points: {pointsUsed, amount}}

    // Points earned from this order
    private Integer pointsEarned;

    // Status: PENDING, PAID, FAILED, PENDING_UPI, CANCELLED
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }

    public Double getShipping() { return shipping; }
    public void setShipping(Double shipping) { this.shipping = shipping; }

    public Double getTax() { return tax; }
    public void setTax(Double tax) { this.tax = tax; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentDetails() { return paymentDetails; }
    public void setPaymentDetails(String paymentDetails) { this.paymentDetails = paymentDetails; }

    public String getDiscounts() { return discounts; }
    public void setDiscounts(String discounts) { this.discounts = discounts; }

    public Integer getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(Integer pointsEarned) { this.pointsEarned = pointsEarned; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
