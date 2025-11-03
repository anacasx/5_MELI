package com.meli.orders.service;

import com.meli.orders.entity.Order;
import com.meli.orders.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for OrderService class.
 * Tests business logic without database interaction using mocks.
 */
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private Order testOrder;

    /**
     * Sets up test data before each test execution.
     */
    @BeforeEach
    void setUp() {
        testOrder = new Order("CUST-001", "Product A, Product B", 150.00, LocalDateTime.now());
        testOrder.setId(1L);
    }

    /**
     * Tests successful order creation.
     */
    @Test
    void testCreateOrder_Success() {
        // Arrange
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        // Act
        Order createdOrder = orderService.createOrder(testOrder);

        // Assert
        assertNotNull(createdOrder);
        assertEquals("CUST-001", createdOrder.getCustomerId());
        assertEquals(150.00, createdOrder.getTotal());
        verify(orderRepository, times(1)).save(testOrder);
    }

    /**
     * Tests retrieving an existing order by ID.
     */
    @Test
    void testGetOrder_Found() {
        // Arrange
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        // Act
        Order foundOrder = orderService.getOrder(1L);

        // Assert
        assertNotNull(foundOrder);
        assertEquals(1L, foundOrder.getId());
        assertEquals("CUST-001", foundOrder.getCustomerId());
        verify(orderRepository, times(1)).findById(1L);
    }

    /**
     * Tests retrieving a non-existent order.
     */
    @Test
    void testGetOrder_NotFound() {
        // Arrange
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Order foundOrder = orderService.getOrder(999L);

        // Assert
        assertNull(foundOrder);
        verify(orderRepository, times(1)).findById(999L);
    }

    /**
     * Tests retrieving all orders.
     */
    @Test
    void testGetAllOrders_Success() {
        // Arrange
        Order order2 = new Order("CUST-002", "Product C", 200.00, LocalDateTime.now());
        order2.setId(2L);
        List<Order> orderList = Arrays.asList(testOrder, order2);
        when(orderRepository.findAll()).thenReturn(orderList);

        // Act
        List<Order> orders = orderService.getAllOrders();

        // Assert
        assertNotNull(orders);
        assertEquals(2, orders.size());
        verify(orderRepository, times(1)).findAll();
    }

    /**
     * Tests successful order update.
     */
    @Test
    void testUpdateOrder_Success() {
        // Arrange
        Order updatedDetails = new Order("CUST-001-UPDATED", "Product A, Product B, Product C", 250.00, LocalDateTime.now());
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        // Act
        Order updatedOrder = orderService.updateOrder(1L, updatedDetails);

        // Assert
        assertNotNull(updatedOrder);
        assertEquals("CUST-001-UPDATED", updatedOrder.getCustomerId());
        assertEquals(250.00, updatedOrder.getTotal());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).save(testOrder);
    }

    /**
     * Tests updating a non-existent order.
     */
    @Test
    void testUpdateOrder_NotFound() {
        // Arrange
        Order updatedDetails = new Order("CUST-999", "Product X", 100.00, LocalDateTime.now());
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Order updatedOrder = orderService.updateOrder(999L, updatedDetails);

        // Assert
        assertNull(updatedOrder);
        verify(orderRepository, times(1)).findById(999L);
        verify(orderRepository, never()).save(any(Order.class));
    }

    /**
     * Tests successful order deletion.
     */
    @Test
    void testDeleteOrder_Success() {
        // Arrange
        doNothing().when(orderRepository).deleteById(1L);

        // Act
        orderService.deleteOrder(1L);

        // Assert
        verify(orderRepository, times(1)).deleteById(1L);
    }
}