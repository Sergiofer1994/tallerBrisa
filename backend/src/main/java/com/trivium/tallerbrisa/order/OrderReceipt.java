package com.trivium.tallerbrisa.order;

import java.util.List;

public record OrderReceipt(
        String orderReference,
        String email,
        String paymentMethod,
        List<LineItem> items,
        long subtotalCents,
        long shippingCents,
        long totalCents
) {
    public OrderReceipt {
        items = List.copyOf(items);
    }

    public record LineItem(String productName, int quantity, long unitPriceCents) {
    }
}
