package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Payment;
import java.util.List;

public interface PaymentService {
    Payment createPayment(Payment entity);
    Payment getPaymentById(Long id);
    List<Payment> getAllPayments();
    Payment updatePayment(Long id, Payment entity);
    void deletePayment(Long id);
}
