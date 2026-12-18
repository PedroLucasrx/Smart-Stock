
package com.smartstock.backend.repository;

import com.smartstock.backend.entity.StockEntryItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockEntryItemRepository extends JpaRepository<StockEntryItem, Long> {

    List<StockEntryItem> findByStockEntryId(Long stockEntryId);

    List<StockEntryItem> findByProductId(Long productId);
}
