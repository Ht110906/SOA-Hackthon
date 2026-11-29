
package com.omnistock.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import com.omnistock.inventory.model.Inventory;
import com.omnistock.inventory.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "http://localhost:5173")
public class InventoryController {

    private final InventoryService service;

    @Value("${server.port}")
    private String serverPort;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    // 1. Get all inventory records
    @GetMapping
    public List<Inventory> getAll() {
        return service.getAll();
    }

    // 2. Get inventory by ID
    @GetMapping("/{id}")
    public Inventory getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // 3. Add inventory
    @PostMapping
    public Inventory add(@RequestBody Inventory inventory) {
        return service.add(inventory);
    }

    // 4. Get inventory by Product ID
    @GetMapping("/product/{productId}")
    public List<Inventory> getByProduct(
            @PathVariable Long productId) {
        return service.getByProduct(productId);
    }

    // 5. Get inventory by Warehouse ID
    @GetMapping("/warehouse/{warehouseId}")
    public List<Inventory> getByWarehouse(
            @PathVariable Long warehouseId) {
        return service.getByWarehouse(warehouseId);
    }

    // 6. Get low-stock inventory
    @GetMapping("/low-stock")
    public List<Inventory> getLowStock() {
        return service.getLowStock();
    }

    // 7. Update inventory
    @PutMapping("/{id}")
    public Inventory update(
            @PathVariable Long id,
            @RequestBody Inventory inventory) {
        return service.update(id, inventory);
    }

    // 8. Reserve stock
    @PostMapping("/reserve")
    public Inventory reserveStock(
            @RequestBody Inventory inventory) {
        return service.reserveStock(inventory);
    }

    // 9. Release stock
    @PostMapping("/release")
    public Inventory releaseStock(
            @RequestBody Inventory inventory) {
        return service.releaseStock(inventory);
    }

    // 10. Delete inventory
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Inventory deleted successfully";
    }

    // 11. Identify the running instance (Load Balancing)
    @GetMapping("/instance")
    public String getInstance() {
        return "Inventory Service running on port: " + serverPort;
    }
}
