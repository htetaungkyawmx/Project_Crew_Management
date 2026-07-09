package com.gws.project_crew_management.dto.request;

import com.gws.project_crew_management.enums.PaymentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    private String contractId;

    @NotNull(message = "Payment date is required")
    private LocalDate paymentDate;

    @NotNull(message = "Payment amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal paymentAmount;

    private String currency;
    private String paymentType;
    private String paymentMethod;
    private String transactionId;

    @NotNull(message = "Status is required")
    private PaymentStatus status;

    private String remarks;
}