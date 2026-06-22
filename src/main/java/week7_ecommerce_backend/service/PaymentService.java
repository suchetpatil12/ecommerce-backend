package week7_ecommerce_backend.service;


import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import week7_ecommerce_backend.entity.Payment;
import week7_ecommerce_backend.enums.PaymentStatus;
import week7_ecommerce_backend.repository.PaymentRepository;

import java.util.List;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPayment(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment Not Found"));
    }

    public Payment processPayment(Payment payment) {

        payment.setPaymentStatus(PaymentStatus.SUCCESS);

        return paymentRepository.save(payment);
    }

    public Payment updatePayment(Long id, Payment payment) {

        Payment existing = getPayment(id);

        existing.setPaymentStatus(payment.getPaymentStatus());
        existing.setTransactionId(payment.getTransactionId());

        return paymentRepository.save(existing);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }

}
