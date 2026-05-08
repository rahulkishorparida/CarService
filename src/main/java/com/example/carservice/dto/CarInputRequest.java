package com.example.carservice.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CarInputRequest(
        @NotBlank(message = "Brand is required")
        @Size(min = 3, message = "Brand must have at least 3 characters")
        String brand,

        @Positive(message = "Price must be positive")
        BigDecimal price

) {}
