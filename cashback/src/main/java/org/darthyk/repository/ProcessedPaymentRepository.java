package org.darthyk.repository;

import org.darthyk.entity.ProcessedPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProcessedPaymentRepository extends JpaRepository<ProcessedPayment, UUID> {
}
