package com.trivium.tallerbrisa.order;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

import com.trivium.tallerbrisa.exception.ResourceNotFoundException;
import com.trivium.tallerbrisa.product.Product;
import com.trivium.tallerbrisa.product.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderConfirmationService {
    private final ProductRepository productRepository;
    private final ResendEmailService resendEmailService;

    public OrderConfirmationService(ProductRepository productRepository, ResendEmailService resendEmailService) {
        this.productRepository = productRepository;
        this.resendEmailService = resendEmailService;
    }

    public OrderConfirmationResponse confirm(OrderConfirmationRequest request) {
        List<OrderReceipt.LineItem> items = request.items().stream()
                .map(this::toLineItem)
                .toList();
        long subtotalCents = items.stream()
                .mapToLong(item -> item.unitPriceCents() * item.quantity())
                .sum();
        long shippingCents = subtotalCents >= 6000 ? 0 : 490;
        String orderReference = "TB-" + UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase(Locale.ROOT);

        OrderReceipt receipt = new OrderReceipt(
                orderReference,
                request.email(),
                request.paymentMethod(),
                items,
                subtotalCents,
                shippingCents,
                subtotalCents + shippingCents
        );
        resendEmailService.send(receipt);
        return new OrderConfirmationResponse(orderReference);
    }

    private OrderReceipt.LineItem toLineItem(OrderConfirmationRequest.Item item) {
        Product product = productRepository.findBySlug(item.slug())
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + item.slug()));
        if (item.quantity() > product.getStock()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La cantidad solicitada supera el stock disponible.");
        }
        return new OrderReceipt.LineItem(product.getName(), item.quantity(), product.getPriceCents());
    }
}
