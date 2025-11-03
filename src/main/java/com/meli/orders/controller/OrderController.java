package com.meli.orders.controller;

import com.meli.orders.entity.Order;
import com.meli.orders.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing orders.
 * Provides endpoints for CRUD operations on orders.
 */
@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Management", description = "Endpoints for managing customer orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;

    /**
     * Creates a new order.
     * @param order The order to create.
     * @return The created order with HTTP status 201 (Created).
     */
    @PostMapping
    @Operation(summary = "Create a new order", 
               description = "Creates a new order in the system and stores it in the database")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", 
                     description = "Order created successfully",
                     content = @Content(schema = @Schema(implementation = Order.class))),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid order data provided",
                     content = @Content)
    })
    public ResponseEntity<Order> createOrder(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Order object to be created", 
                required = true)
            @RequestBody Order order) {
        Order createdOrder = orderService.createOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    /**
     * Retrieves an order by ID.
     * @param id The ID of the order.
     * @return The order if found, otherwise 404.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID", 
               description = "Retrieves a specific order by its unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Order found successfully",
                     content = @Content(schema = @Schema(implementation = Order.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Order not found",
                     content = @Content)
    })
    public ResponseEntity<Order> getOrder(
            @Parameter(description = "ID of the order to retrieve", required = true)
            @PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }

    /**
     * Retrieves all orders.
     * @return List of all orders.
     */
    @GetMapping
    @Operation(summary = "Get all orders", 
               description = "Retrieves a list of all orders in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Orders retrieved successfully",
                     content = @Content(schema = @Schema(implementation = List.class)))
    })
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    /**
     * Updates an existing order.
     * @param id The ID of the order to update.
     * @param order The updated order details.
     * @return The updated order or 404 if not found.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update an order", 
               description = "Updates an existing order with new information")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Order updated successfully",
                     content = @Content(schema = @Schema(implementation = Order.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Order not found",
                     content = @Content)
    })
    public ResponseEntity<Order> updateOrder(
            @Parameter(description = "ID of the order to update", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Updated order object", 
                required = true)
            @RequestBody Order order) {
        Order updatedOrder = orderService.updateOrder(id, order);
        return updatedOrder != null ? ResponseEntity.ok(updatedOrder) : ResponseEntity.notFound().build();
    }

    /**
     * Deletes an order by ID.
     * @param id The ID of the order to delete.
     * @return 204 No Content if successful.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an order", 
               description = "Removes an order from the system by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", 
                     description = "Order deleted successfully"),
        @ApiResponse(responseCode = "404", 
                     description = "Order not found")
    })
    public ResponseEntity<Void> deleteOrder(
            @Parameter(description = "ID of the order to delete", required = true)
            @PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}