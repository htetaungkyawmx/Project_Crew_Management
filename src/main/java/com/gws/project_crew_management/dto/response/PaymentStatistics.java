package com.gws.project_crew_management.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PaymentStatistics {
    private long totalPayments;
    private long pendingPayments;
    private long paidPayments;
    private long overduePayments;
    private BigDecimal totalAmount;
    private BigDecimal averageAmount;
}