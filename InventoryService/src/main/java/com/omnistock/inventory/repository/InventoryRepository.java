
package com.omnistock.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.omnistock.inventory.model.Inventory;

public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {

    // Find stock by product and warehouse
    Optional<Inventory> findByProductIdAndWarehouseId(
            Long productId, Long warehouseId);

    // Find all warehouses containing a product
    List<Inventory> findByProductId(Long productId);

    // Find low-stock products
    List<Inventory> findByQuantityLessThanEqual(Integer quantity);

    // Find inventory for a particular warehouse
    List<Inventory> findByWarehouseId(Long warehouseId);
}
