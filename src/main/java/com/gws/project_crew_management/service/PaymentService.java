package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.PaymentRequest;
import com.gws.project_crew_management.dto.response.PaymentResponse;
import com.gws.project_crew_management.dto.response.PaymentStatistics;
import com.gws.project_crew_management.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {
    PaymentResponse createPayment(PaymentRequest request);
    PaymentResponse updatePayment(String id, PaymentRequest request);
    void deletePayment(String id);
    PaymentResponse getPaymentById(String id);
    Page<PaymentResponse> getAllPayments(String search, String crewId, String status, Pageable pageable);
    Page<PaymentResponse> getPaymentsByCrew(String crewId, Pageable pageable);
    PaymentStatistics getPaymentStatistics();
}