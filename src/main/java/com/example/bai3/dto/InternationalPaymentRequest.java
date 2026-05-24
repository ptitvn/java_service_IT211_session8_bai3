package com.example.bai3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InternationalPaymentRequest {
    @Min(1)
    private double amount;

    @NotBlank
    private String currency;
}
