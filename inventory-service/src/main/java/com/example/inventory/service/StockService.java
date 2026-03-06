package com.example.inventory.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StockService {

    private static final Logger log = LoggerFactory.getLogger(StockService.class);
    private final Map<String, Integer> stock = new ConcurrentHashMap<>();

    public void updateStock(String item, int quantity) {
        int current = stock.getOrDefault(item, 100);
        int updated = Math.max(0, current - quantity);
        stock.put(item, updated);
        log.info("Stock updated: {} -> {} (deducted {})", item, updated, quantity);
    }

    public Map<String, Integer> getStock() {
        return Map.copyOf(stock);
    }
}
