package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import java.util.List;

public interface StockMovementService {
    StockMovement createStockMovement(StockMovement stockMovement);
    List<StockMovement> getAllStockMovements();
    StockMovement updateStockMovement(int id, StockMovement stockMovement);
    void deleteStockMovement(int id);
}
