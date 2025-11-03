package com.meli.orders.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents an order in the online store.
 */
@Entity
@Table(name = "orders")
@Schema(description = "Order entity representing a customer purchase")
public class Order {
    
    /**
     * Unique identifier for the order.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the order", 
            example = "1", 
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    /**
     * Identifier of the customer who placed the order.
     */
    @Schema(description = "Customer identifier who placed the order", 
            example = "CUST-12345", 
            required = true)
    private String customerId;

    /**
     * Details of the products in the order.
     */
    @Schema(description = "Comma-separated list of products in the order", 
            example = "Product A, Product B, Product C", 
            required = true)
    private String productDetails;

    /**
     * Total amount of the order.
     */
    @Schema(description = "Total amount of the order in USD", 
            example = "299.99", 
            required = true)
    private double total;

    /**
     * Date and time when the order was created.
     */
    @Schema(description = "Timestamp when the order was created", 
            example = "2025-11-03T10:15:30", 
            accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime orderDate;

    // Empty constructor required by JPA
    public Order() {}

    // Constructor with parameters
    public Order(String customerId, String productDetails, double total, LocalDateTime orderDate) {
        this.customerId = customerId;
        this.productDetails = productDetails;
        this.total = total;
        this.orderDate = orderDate;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getProductDetails() { return productDetails; }
    public void setProductDetails(String productDetails) { this.productDetails = productDetails; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
}