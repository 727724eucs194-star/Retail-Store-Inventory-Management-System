package com.examly.springapp.controller;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stockentries")
public class StockEntryController {

    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping
    public ResponseEntity<StockEntry> createStockEntry(@RequestBody StockEntry stockEntry) {
        StockEntry saved = stockEntryService.createStockEntry(stockEntry);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockEntry>> getAllStockEntries() {
        List<StockEntry> list = stockEntryService.getAllStockEntries();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockEntry> updateStockEntry(@PathVariable int id, @RequestBody StockEntry stockEntry) {
        StockEntry updated = stockEntryService.updateStockEntry(id, stockEntry);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockEntry(@PathVariable int id) {
        stockEntryService.deleteStockEntry(id);
        return ResponseEntity.noContent().build();
    }
}
