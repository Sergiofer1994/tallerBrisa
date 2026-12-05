package com.trivium.tallerbrisa.order;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record OrderConfirmationRequest(
        @NotBlank @Email @Size(max = 254) String email,
        @NotBlank @Pattern(regexp = "card|google-pay") String paymentMethod,
        @NotEmpty @Size(max = 20) List<@Valid Item> items
) {
    public record Item(
            @NotBlank @Size(max = 80) String slug,
            @Min(1) @Max(20) int quantity
    ) {
    }
}
