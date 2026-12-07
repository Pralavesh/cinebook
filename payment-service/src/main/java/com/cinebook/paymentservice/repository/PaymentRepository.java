
package com.cinebook.paymentservice.repository;

import com.cinebook.paymentservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByTransactionReference(String transactionReference);

    List<Payment> findByBookingId(Long bookingId);

    boolean existsByTransactionReference(String transactionReference);
}
