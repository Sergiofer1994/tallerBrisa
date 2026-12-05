package com.trivium.tallerbrisa.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import com.trivium.tallerbrisa.product.Product;
import com.trivium.tallerbrisa.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class OrderConfirmationServiceTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private ResendEmailService resendEmailService;

    @Captor
    private ArgumentCaptor<OrderReceipt> receiptCaptor;

    private OrderConfirmationService service;

    @BeforeEach
    void setUp() {
        service = new OrderConfirmationService(productRepository, resendEmailService);
    }

    @Test
    void calculatesTotalsFromCatalogAndSendsOrderReceipt() {
        Product product = Product.builder()
                .slug("taza-duna")
                .name("Taza Duna")
                .priceCents(1800)
                .stock(10)
                .build();
        when(productRepository.findBySlug("taza-duna")).thenReturn(Optional.of(product));

        OrderConfirmationResponse response = service.confirm(new OrderConfirmationRequest(
                "cliente@example.com",
                "card",
                List.of(new OrderConfirmationRequest.Item("taza-duna", 2))
        ));

        verify(resendEmailService).send(receiptCaptor.capture());
        OrderReceipt receipt = receiptCaptor.getValue();
        assertEquals(response.orderReference(), receipt.orderReference());
        assertEquals(3600, receipt.subtotalCents());
        assertEquals(490, receipt.shippingCents());
        assertEquals(4090, receipt.totalCents());
        assertEquals(2, receipt.items().getFirst().quantity());
    }

    @Test
    void doesNotSendReceiptWhenRequestedQuantityExceedsStock() {
        Product product = Product.builder()
                .slug("taza-duna")
                .name("Taza Duna")
                .priceCents(1800)
                .stock(1)
                .build();
        when(productRepository.findBySlug("taza-duna")).thenReturn(Optional.of(product));

        assertThrows(ResponseStatusException.class, () -> service.confirm(new OrderConfirmationRequest(
                "cliente@example.com",
                "card",
                List.of(new OrderConfirmationRequest.Item("taza-duna", 2))
        )));

        verifyNoInteractions(resendEmailService);
    }
}
