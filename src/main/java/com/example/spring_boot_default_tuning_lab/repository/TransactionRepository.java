package com.example.spring_boot_default_tuning_lab.repository;

import com.example.spring_boot_default_tuning_lab.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    Page<Transaction> findByStatusOrderByCreatedAtDesc(
            String status,
            Pageable pageable
    );
}
