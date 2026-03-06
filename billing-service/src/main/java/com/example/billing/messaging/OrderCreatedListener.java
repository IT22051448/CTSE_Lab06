package com.example.billing.messaging;

import com.example.billing.service.InvoiceService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);
    private final InvoiceService invoiceService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public OrderCreatedListener(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @KafkaListener(topics = "order-topic", groupId = "billing-service-group")
    public void consumeOrderCreated(String message) {
        log.info("Billing received OrderCreated event: {}", message);
        try {
            JsonNode node = objectMapper.readTree(message);
            String orderId = node.has("orderId") ? node.get("orderId").asText() : "UNKNOWN";
            String item = node.has("item") ? node.get("item").asText() : "unknown";
            int quantity = node.has("quantity") ? node.get("quantity").asInt(1) : 1;
            invoiceService.generateInvoice(orderId, item, quantity);
        } catch (Exception e) {
            log.warn("Could not parse order event: {}", e.getMessage());
        }
    }
}
