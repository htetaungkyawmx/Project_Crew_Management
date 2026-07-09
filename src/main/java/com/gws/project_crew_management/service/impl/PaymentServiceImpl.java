package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.PaymentRequest;
import com.gws.project_crew_management.dto.response.PaymentResponse;
import com.gws.project_crew_management.dto.response.PaymentStatistics;
import com.gws.project_crew_management.entity.Payment;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.enums.PaymentStatus;
import com.gws.project_crew_management.exception.BadRequestException;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.PaymentMapper;
import com.gws.project_crew_management.repository.PaymentRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final CrewRepository crewRepository;
    private final PaymentMapper paymentMapper;

    @Transactional
    public PaymentResponse create(PaymentRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Payment payment = paymentMapper.toEntity(request);
        payment.setCrew(crew);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setUpdatedAt(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment created successfully with ID: {}", savedPayment.getId());
        return paymentMapper.toResponse(savedPayment);
    }

    @Transactional
    public PaymentResponse update(String id, PaymentRequest request) {
        Payment existing = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ID: " + id));

        // Update crew if changed
        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        paymentMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Payment updated = paymentRepository.save(existing);
        log.info("Payment updated successfully with ID: {}", updated.getId());
        return paymentMapper.toResponse(updated);
    }

    @Transactional
    public void delete(String id) {
        paymentRepository.deleteById(id);
        log.info("Payment deleted successfully with ID: {}", id);
    }

    public PaymentResponse getById(String id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ID: " + id));
        return paymentMapper.toResponse(payment);
    }

    public Page<PaymentResponse> getAll(Pageable pageable) {
        return paymentRepository.findAll(pageable)
                .map(paymentMapper::toResponse);
    }

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {
        return create(request);
    }

    @Override
    public PaymentResponse updatePayment(String id, PaymentRequest request) {
        return update(id, request);
    }

    @Override
    public void deletePayment(String id) {
        delete(id);
    }

    @Override
    public PaymentResponse getPaymentById(String id) {
        return getById(id);
    }

    @Override
    public Page<PaymentResponse> getAllPayments(String search, String crewId, String status, Pageable pageable) {
        Page<Payment> payments;

        if (search != null && !search.isEmpty()) {
            payments = paymentRepository.searchPayments(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            payments = paymentRepository.findByCrewId(crewId, pageable);
        } else if (status != null && !status.isEmpty()) {
            payments = paymentRepository.findByStatus(status, pageable);
        } else {
            payments = paymentRepository.findAll(pageable);
        }

        return payments.map(paymentMapper::toResponse);
    }

    @Override
    public Page<PaymentResponse> getPaymentsByCrew(String crewId, Pageable pageable) {
        return paymentRepository.findByCrewId(crewId, pageable)
                .map(paymentMapper::toResponse);
    }

    @Override
    public PaymentStatistics getPaymentStatistics() {
        long total = paymentRepository.count();
        long pending = paymentRepository.countByStatus(PaymentStatus.PENDING);
        long paid = paymentRepository.countByStatus(PaymentStatus.PAID);
        long overdue = paymentRepository.countByStatus(PaymentStatus.OVERDUE);

        BigDecimal totalAmount = paymentRepository.sumAllAmounts();
        BigDecimal averageAmount = total > 0 ? totalAmount.divide(BigDecimal.valueOf(total), BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO;

        return PaymentStatistics.builder()
                .totalPayments(total)
                .pendingPayments(pending)
                .paidPayments(paid)
                .overduePayments(overdue)
                .totalAmount(totalAmount != null ? totalAmount : BigDecimal.ZERO)
                .averageAmount(averageAmount)
                .build();
    }
}