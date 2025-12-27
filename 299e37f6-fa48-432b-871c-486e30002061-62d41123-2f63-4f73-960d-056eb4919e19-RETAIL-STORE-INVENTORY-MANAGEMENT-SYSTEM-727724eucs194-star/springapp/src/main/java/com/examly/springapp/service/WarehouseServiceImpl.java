package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepo warehouseRepo;

    @Override
    public Warehouse createWarehouse(Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepo.findById(id).orElse(null);
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existing = warehouseRepo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());
        return warehouseRepo.save(existing);
    }

    @Override
    public boolean deleteWarehouse(Long id) {
        if (!warehouseRepo.existsById(id)) return false;
        warehouseRepo.deleteById(id);
        return true;
    }

    @Override
    public List<Warehouse> getWarehouseByLocation(String location) {
        return warehouseRepo.findByLocation(location);
    }

    @Override
    public List<Warehouse> getWarehouseByLocationAndName(String location, String name) {
        return warehouseRepo.findByLocationAndName(location, name);
    }
}
