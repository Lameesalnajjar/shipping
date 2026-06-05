package com.example.inventoryservice.controller;

import com.example.inventoryservice.model.StockItem;
import com.example.inventoryservice.repository.StockItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private StockItemRepository stockItemRepository;

    // دالة لفحص التوافر
    @GetMapping("/check")
    public boolean checkAvailability(@RequestParam String sku, @RequestParam Integer qty) {
        return stockItemRepository.findByProductSku(sku)
                .map(item -> item.getQuantity() >= qty)
                .orElse(false);
    }

    // دالة لإضافة منتج جديد للمخزن وتحديد كميته
    @PostMapping("/add")
    public StockItem addStockItem(@RequestBody StockItem stockItem) {
        return stockItemRepository.save(stockItem);
    }
}