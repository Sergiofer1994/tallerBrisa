package com.trivium.tallerbrisa.order;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderConfirmationController {
    private final OrderConfirmationService orderConfirmationService;

    public OrderConfirmationController(OrderConfirmationService orderConfirmationService) {
        this.orderConfirmationService = orderConfirmationService;
    }

    @PostMapping("/demo-confirmation")
    public OrderConfirmationResponse sendDemoConfirmation(@Valid @RequestBody OrderConfirmationRequest request) {
        return orderConfirmationService.confirm(request);
    }
}
