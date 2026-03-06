package com.example.billing.model;

public record Invoice(String invoiceId, String orderId, String item, int quantity, double amount) {}
