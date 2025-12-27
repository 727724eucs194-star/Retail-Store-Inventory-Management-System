package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import java.util.List;

public interface WarehouseService {

    Warehouse createWarehouse(Warehouse warehouse);

    List<Warehouse> getAllWarehouses();

    Warehouse getWarehouseById(Long id);

    Warehouse updateWarehouse(Long id, Warehouse warehouse);

    boolean deleteWarehouse(Long id);

    List<Warehouse> getWarehouseByLocation(String location);

    List<Warehouse> getWarehouseByLocationAndName(String location, String name);
}
