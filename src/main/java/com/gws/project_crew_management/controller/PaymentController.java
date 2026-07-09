package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.PaymentRequest;
import com.gws.project_crew_management.dto.response.PaymentResponse;
import com.gws.project_crew_management.dto.response.PaymentStatistics;
import com.gws.project_crew_management.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping
    public ResponseEntity<Page<PaymentResponse>> getAllPayments(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            @RequestParam(required = false) String status,
            Pageable pageable) {
        return ResponseEntity.ok(paymentService.getAllPayments(search, crewId, status, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable String id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<PaymentResponse>> getPaymentsByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByCrew(crewId, pageable));
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest paymentRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(paymentRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponse> updatePayment(@PathVariable String id, @Valid @RequestBody PaymentRequest paymentRequest) {
        return ResponseEntity.ok(paymentService.updatePayment(id, paymentRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable String id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/statistics")
    public ResponseEntity<PaymentStatistics> getPaymentStatistics() {
        return ResponseEntity.ok(paymentService.getPaymentStatistics());
    }
}