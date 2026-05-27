package com.example.java_service_ss12_b3.service;

import com.example.java_service_ss12_b3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders = orderService.getAllOrders();

        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {

        Order order = orderService.getOrderById(1L);

        assertNotNull(order);
        assertEquals("Nguyen Van A", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderService.getOrderById(999L)
        );

        assertEquals("Order not found", exception.getMessage());
    }

    @Test
    void addOrder_Success() {

        Order newOrder = new Order(
                null,
                "Le Van C",
                "Keyboard",
                1,
                100.0
        );

        Order savedOrder = orderService.addOrder(newOrder);

        assertNotNull(savedOrder.getId());
        assertEquals(3L, savedOrder.getId());
    }

    @Test
    void updateOrder_Success() {

        Order updatedOrder = new Order(
                null,
                "Updated User",
                "Monitor",
                3,
                900.0
        );

        Order result = orderService.updateOrder(1L, updatedOrder);

        assertEquals("Updated User", result.getCustomerName());
        assertEquals("Monitor", result.getProduct());
    }

    @Test
    void deleteOrder_RemovesElement() {

        int beforeSize = orderService.getAllOrders().size();

        orderService.deleteOrder(1L);

        int afterSize = orderService.getAllOrders().size();

        assertEquals(beforeSize - 1, afterSize);
    }
}