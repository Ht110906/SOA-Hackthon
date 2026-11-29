
package com.omnistock.inventory.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.omnistock.inventory.model.Inventory;
import com.omnistock.inventory.repository.InventoryRepository;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    public List<Inventory> getAll() {
        return repository.findAll();
    }

    public Inventory getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Inventory not found: " + id));
    }

    public List<Inventory> getByProduct(Long productId) {
        return repository.findByProductId(productId);
    }

    public List<Inventory> getByWarehouse(Long warehouseId) {
        return repository.findByWarehouseId(warehouseId);
    }

    public List<Inventory> getLowStock() {
        return repository.findAll().stream()
                .filter(item -> item.getQuantity() != null
                        && item.getReorderLevel() != null
                        && item.getQuantity() <= item.getReorderLevel())
                .toList();
    }

    public Inventory add(Inventory inventory) {
        if (inventory.getQuantity() == null
                || inventory.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }
        return repository.save(inventory);
    }

    public Inventory update(Long id, Inventory data) {
        Inventory inventory = getById(id);

        if (data.getQuantity() == null || data.getQuantity() < 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        inventory.setQuantity(data.getQuantity());
        inventory.setReorderLevel(data.getReorderLevel());

        return repository.save(inventory);
    }

    @Transactional
    public Inventory reserveStock(Inventory request) {
        Inventory inventory = repository
                .findByProductIdAndWarehouseId(
                        request.getProductId(),
                        request.getWarehouseId())
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found"));

        if (request.getQuantity() == null
                || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Invalid reserve quantity");
        }

        if (inventory.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        inventory.setQuantity(
                inventory.getQuantity() - request.getQuantity());

        return repository.save(inventory);
    }

    @Transactional
    public Inventory releaseStock(Inventory request) {
        Inventory inventory = repository
                .findByProductIdAndWarehouseId(
                        request.getProductId(),
                        request.getWarehouseId())
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found"));

        if (request.getQuantity() == null
                || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Invalid release quantity");
        }

        inventory.setQuantity(
                inventory.getQuantity() + request.getQuantity());

        return repository.save(inventory);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Inventory not found: " + id);
        }
        repository.deleteById(id);
    }
}
