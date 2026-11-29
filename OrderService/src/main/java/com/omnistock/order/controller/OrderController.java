
package com.omnistock.order.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.omnistock.order.model.CustomerOrder;
import com.omnistock.order.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create order
    @PostMapping
    public CustomerOrder create(@RequestBody CustomerOrder order) {
        return orderService.createOrder(order);
    }

    // Get all orders
    @GetMapping
    public List<CustomerOrder> getAll() {
        return orderService.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public CustomerOrder get(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    // Update order status
    @PutMapping("/{id}/status")
    public CustomerOrder updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return orderService.updateStatus(id, status);
    }
}
