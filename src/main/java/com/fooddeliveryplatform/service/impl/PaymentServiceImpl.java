package com.fooddeliveryplatform.service.impl;

import com.fooddeliveryplatform.entity.Payment;
import com.fooddeliveryplatform.repository.PaymentRepository;
import com.fooddeliveryplatform.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;

    @Autowired
    public PaymentServiceImpl(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Payment createPayment(Payment entity) {
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return repository.save(entity);
    }

    @Override
    public Payment getPaymentById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    @Override
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    @Override
    public Payment updatePayment(Long id, Payment entity) {
        Payment existing = getPaymentById(id);
        existing.setReferenceId(entity.getReferenceId());
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    @Override
    public void deletePayment(Long id) {
        repository.deleteById(id);
    }
}
