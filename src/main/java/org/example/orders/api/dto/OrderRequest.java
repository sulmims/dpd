package org.example.orders.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;


public record OrderRequest(
        @NotBlank String shipmentNumber,
        @Email @NotBlank String receiverEmail,
        @Pattern(regexp = "^[A-Z]{2}$") String receiverCountryCode,
        @Pattern(regexp = "^[A-Z]{2}$") String senderCountryCode,
        @Min(0) @Max(100) Integer statusCode
) {}
