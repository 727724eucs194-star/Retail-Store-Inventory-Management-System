package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.repository.StockMovementRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockMovementServiceImpl implements StockMovementService {

    @Autowired
    private StockMovementRepo stockMovementRepo;

    @Override
    public StockMovement createStockMovement(StockMovement stockMovement) {
        return stockMovementRepo.save(stockMovement);
    }

    @Override
    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepo.findAll();
    }

    @Override
    public StockMovement updateStockMovement(int id, StockMovement stockMovement) {
        Optional<StockMovement> existing = stockMovementRepo.findById((long) id);
        if (existing.isPresent()) {
            StockMovement s = existing.get();
            s.setProductName(stockMovement.getProductName());
            s.setQuantity(stockMovement.getQuantity());
            s.setMovementType(stockMovement.getMovementType());
            s.setDate(stockMovement.getDate());
            return stockMovementRepo.save(s);
        }
        return null;
    }

    @Override
    public void deleteStockMovement(int id) {
        stockMovementRepo.deleteById((long) id);
    }
}
