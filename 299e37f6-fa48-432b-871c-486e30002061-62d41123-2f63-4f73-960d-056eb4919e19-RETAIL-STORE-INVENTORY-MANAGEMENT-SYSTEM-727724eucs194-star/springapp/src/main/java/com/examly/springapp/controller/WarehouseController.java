package com.examly.springapp.controller;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse) {
        return ResponseEntity.status(201).body(warehouseService.createWarehouse(warehouse));
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getWarehouseById(id));
    }

@PutMapping("/{id}")
public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id,
@RequestBody Warehouse warehouse) {
return ResponseEntity.ok(warehouseService.updateWarehouse(id, warehouse));
}

@GetMapping("/location/{location}")
public ResponseEntity<?> getByLocation(@PathVariable String location) {
List<Warehouse> list = warehouseService.getWarehouseByLocation(location);
if (list.isEmpty()) {
return ((BodyBuilder) ResponseEntity.noContent())
.body("No warehouses found at location: " + location);
}
return ResponseEntity.ok(list);
}

@GetMapping("/location/{location}/name/{name}")
public ResponseEntity<List<Warehouse>> getByLocationAndName(
@PathVariable String location,
@PathVariable String name) {
return ResponseEntity.ok(
warehouseService.getWarehouseByLocationAndName(location, name)
);
}
}