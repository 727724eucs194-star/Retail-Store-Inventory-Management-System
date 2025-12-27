package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import java.util.List;

public interface StockEntryService {
    StockEntry createStockEntry(StockEntry stockEntry);
    List<StockEntry> getAllStockEntries();
    StockEntry updateStockEntry(int id, StockEntry stockEntry);
    void deleteStockEntry(int id);
}
