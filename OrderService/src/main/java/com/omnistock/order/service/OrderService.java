
package com.omnistock.order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.omnistock.order.model.CustomerOrder;
import com.omnistock.order.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestClient restClient;

    public OrderService(
            OrderRepository repository,
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder builder) {

        this.repository = repository;
        this.restClient = builder.build();
    }

    // Place Order and reserve inventory
    public CustomerOrder createOrder(CustomerOrder order) {

        if (order.getProductId() == null ||
            order.getWarehouseId() == null ||
            order.getQuantity() == null ||
            order.getQuantity() <= 0) {

            throw new IllegalArgumentException(
                    "Invalid order details");
        }

        // Call Inventory Service using Eureka service discovery
        restClient.post()
                .uri("http://INVENTORY-SERVICE/api/inventory/reserve")
                .body(order)
                .retrieve()
                .toBodilessEntity();

        // Save order only after successful inventory reservation
        order.setStatus("Confirmed");

        return repository.save(order);
    }

    // Get all orders
    public List<CustomerOrder> getAllOrders() {
        return repository.findAll();
    }

    // Get order by ID
    public CustomerOrder getOrder(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    // Update order status
    public CustomerOrder updateStatus(Long id, String status) {

        CustomerOrder order = getOrder(id);

        order.setStatus(status);

        return repository.save(order);
    }
}
