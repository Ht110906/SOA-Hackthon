
package com.omnistock.inventory.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.omnistock.inventory.model.Warehouse;
import com.omnistock.inventory.repository.WarehouseRepository;

@Service
public class WarehouseService {

    private final WarehouseRepository repository;

    public WarehouseService(WarehouseRepository repository) {
        this.repository = repository;
    }

    public List<Warehouse> getAll() {
        return repository.findAll();
    }

    public Warehouse getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Warehouse not found: " + id));
    }

    public Warehouse add(Warehouse warehouse) {
        return repository.save(warehouse);
    }

    public Warehouse update(Long id, Warehouse data) {
        Warehouse warehouse = getById(id);

        warehouse.setName(data.getName());
        warehouse.setLocation(data.getLocation());
        warehouse.setManager(data.getManager());
        warehouse.setStatus(data.getStatus());

        return repository.save(warehouse);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Warehouse not found: " + id);
        }
        repository.deleteById(id);
    }
}
