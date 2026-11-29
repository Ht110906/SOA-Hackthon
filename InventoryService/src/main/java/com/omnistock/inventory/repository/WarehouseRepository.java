package com.omnistock.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.omnistock.inventory.model.Warehouse;

public interface WarehouseRepository
        extends JpaRepository<Warehouse, Long> {
}