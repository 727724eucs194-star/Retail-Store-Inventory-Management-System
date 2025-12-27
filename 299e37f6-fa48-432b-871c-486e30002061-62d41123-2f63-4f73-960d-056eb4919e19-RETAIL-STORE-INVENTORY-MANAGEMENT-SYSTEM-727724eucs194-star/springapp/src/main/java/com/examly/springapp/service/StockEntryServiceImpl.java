package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.repository.StockEntryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockEntryServiceImpl implements StockEntryService {

    @Autowired
    private StockEntryRepo stockEntryRepo;

    @Override
    public StockEntry createStockEntry(StockEntry stockEntry) {
        return stockEntryRepo.save(stockEntry);
    }

    @Override
    public List<StockEntry> getAllStockEntries() {
        return stockEntryRepo.findAll();
    }

    @Override
    public StockEntry updateStockEntry(int id, StockEntry stockEntry) {
        Optional<StockEntry> existing = stockEntryRepo.findById((long) id);
        if (existing.isPresent()) {
            StockEntry s = existing.get();
            // update fields if needed
            return stockEntryRepo.save(s);
        }
        return null;
    }

    @Override
    public void deleteStockEntry(int id) {
        stockEntryRepo.deleteById((long) id);
    }
}
