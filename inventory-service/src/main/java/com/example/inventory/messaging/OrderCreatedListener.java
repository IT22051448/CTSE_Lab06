package com.example.inventory.messaging;

import com.example.inventory.service.StockService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);
    private final StockService stockService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public OrderCreatedListener(StockService stockService) {
        this.stockService = stockService;
    }

    @KafkaListener(topics = "order-topic", groupId = "inventory-service-group")
    public void consumeOrderCreated(String message) {
        log.info("Inventory received OrderCreated event: {}", message);
        try {
            JsonNode node = objectMapper.readTree(message);
            String item = node.has("item") ? node.get("item").asText() : "unknown";
            int quantity = node.has("quantity") ? node.get("quantity").asInt(1) : 1;
            stockService.updateStock(item, quantity);
        } catch (Exception e) {
            log.warn("Could not parse order event, skipping stock update: {}", e.getMessage());
        }
    }
}
