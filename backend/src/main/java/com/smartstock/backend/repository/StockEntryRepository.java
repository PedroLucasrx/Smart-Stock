
package com.smartstock.backend.repository;

import com.smartstock.backend.entity.StockEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockEntryRepository extends JpaRepository<StockEntry, Long> {

    List<StockEntry> findBySupplierId(Long supplierId);
}
