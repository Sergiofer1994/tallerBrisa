package com.trivium.tallerbrisa.product;

public record ProductResponse(
        Long id,
        String slug,
        String name,
        String description,
        long priceCents,
        String color,
        String type,
        int stock
) {
}
