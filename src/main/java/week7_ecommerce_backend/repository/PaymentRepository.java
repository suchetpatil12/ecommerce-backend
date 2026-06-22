  package week7_ecommerce_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import week7_ecommerce_backend.entity.Payment;
import week7_ecommerce_backend.enums.PaymentStatus;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByTransactionId(String transactionId);

    List<Payment> findByPaymentStatus(PaymentStatus paymentStatus);

}

