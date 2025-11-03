package com.meli.orders.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meli.orders.entity.Order;
import com.meli.orders.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for OrderController.
 * Tests the complete flow from HTTP request to database interaction.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class OrderControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Cleans the database before each test.
     */
    @BeforeEach
    void setUp() {
        orderRepository.deleteAll();
    }

    /**
     * Tests creating a new order via POST endpoint.
     */
    @Test
    void testCreateOrder_Success() throws Exception {
        // Arrange
        Order newOrder = new Order("CUST-100", "Laptop, Mouse", 1200.00, LocalDateTime.now());

        // Act & Assert
        mockMvc.perform(post("/api/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newOrder)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.customerId", is("CUST-100")))
                .andExpect(jsonPath("$.productDetails", is("Laptop, Mouse")))
                .andExpect(jsonPath("$.total", is(1200.00)));
    }

    /**
     * Tests retrieving an existing order by ID.
     */
    @Test
    void testGetOrder_Success() throws Exception {
        // Arrange
        Order savedOrder = orderRepository.save(
            new Order("CUST-200", "Keyboard", 50.00, LocalDateTime.now())
        );

        // Act & Assert
        mockMvc.perform(get("/api/orders/{id}", savedOrder.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(savedOrder.getId().intValue())))
                .andExpect(jsonPath("$.customerId", is("CUST-200")))
                .andExpect(jsonPath("$.productDetails", is("Keyboard")))
                .andExpect(jsonPath("$.total", is(50.00)));
    }

    /**
     * Tests retrieving a non-existent order returns 404.
     */
    @Test
    void testGetOrder_NotFound() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/orders/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests retrieving all orders.
     */
    @Test
    void testGetAllOrders_Success() throws Exception {
        // Arrange
        orderRepository.save(new Order("CUST-300", "Monitor", 300.00, LocalDateTime.now()));
        orderRepository.save(new Order("CUST-301", "Webcam", 80.00, LocalDateTime.now()));

        // Act & Assert
        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].customerId", is("CUST-300")))
                .andExpect(jsonPath("$[1].customerId", is("CUST-301")));
    }

    /**
     * Tests updating an existing order.
     */
    @Test
    void testUpdateOrder_Success() throws Exception {
        // Arrange
        Order savedOrder = orderRepository.save(
            new Order("CUST-400", "Tablet", 500.00, LocalDateTime.now())
        );
        Order updatedOrder = new Order("CUST-400-UPDATED", "Tablet Pro", 600.00, LocalDateTime.now());

        // Act & Assert
        mockMvc.perform(put("/api/orders/{id}", savedOrder.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedOrder)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId", is("CUST-400-UPDATED")))
                .andExpect(jsonPath("$.productDetails", is("Tablet Pro")))
                .andExpect(jsonPath("$.total", is(600.00)));
    }

    /**
     * Tests updating a non-existent order returns 404.
     */
    @Test
    void testUpdateOrder_NotFound() throws Exception {
        // Arrange
        Order updatedOrder = new Order("CUST-999", "Product", 100.00, LocalDateTime.now());

        // Act & Assert
        mockMvc.perform(put("/api/orders/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedOrder)))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests deleting an order.
     */
    @Test
    void testDeleteOrder_Success() throws Exception {
        // Arrange
        Order savedOrder = orderRepository.save(
            new Order("CUST-500", "Headphones", 150.00, LocalDateTime.now())
        );

        // Act & Assert
        mockMvc.perform(delete("/api/orders/{id}", savedOrder.getId()))
                .andExpect(status().isNoContent());

        // Verify deletion
        mockMvc.perform(get("/api/orders/{id}", savedOrder.getId()))
                .andExpect(status().isNotFound());
    }
}