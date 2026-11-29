package com.omnistock.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omnistock.order.model.CustomerOrder;

public interface OrderRepository
        extends JpaRepository<CustomerOrder, Long> {
}