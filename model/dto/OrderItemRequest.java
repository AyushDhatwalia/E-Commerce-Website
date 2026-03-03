package org.example.ecommerce1.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
