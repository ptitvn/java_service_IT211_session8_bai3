package com.example.bai3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequest {
    @NotBlank
    @Pattern(regexp = "^[A-Z0-9]+$", message = "TransactionCode chỉ được chứa chữ và số")
    private String transactionCode;

    @Min(1)
    private double amount;
}
