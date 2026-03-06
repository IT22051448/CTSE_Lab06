package com.example.billing.service;

import com.example.billing.model.Invoice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class InvoiceService {

    private static final Logger log = LoggerFactory.getLogger(InvoiceService.class);
    private static final double UNIT_PRICE = 99.99;
    private final List<Invoice> invoices = new CopyOnWriteArrayList<>();

    public Invoice generateInvoice(String orderId, String item, int quantity) {
        String invoiceId = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        double amount = quantity * UNIT_PRICE;
        Invoice invoice = new Invoice(invoiceId, orderId, item, quantity, amount);
        invoices.add(invoice);
        log.info("Invoice generated: {} for order {} - {} x {} = {}", invoiceId, orderId, item, quantity, amount);
        return invoice;
    }

    public List<Invoice> getInvoices() {
        return new ArrayList<>(invoices);
    }
}
