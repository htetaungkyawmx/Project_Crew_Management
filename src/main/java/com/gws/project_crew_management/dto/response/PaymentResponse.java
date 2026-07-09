package com.gws.project_crew_management.dto.response;

import com.gws.project_crew_management.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String contractId;
    private String contractNumber;
    private LocalDate paymentDate;
    private BigDecimal paymentAmount;
    private String currency;
    private String paymentType;
    private String paymentMethod;
    private String transactionId;
    private PaymentStatus status;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}