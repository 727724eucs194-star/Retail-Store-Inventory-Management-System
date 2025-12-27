package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.StockEntry;

@Repository
public interface StockRepo extends JpaRepository<StockEntry, Long> {
    // Use StockEntry as the entity instead of Product
}
