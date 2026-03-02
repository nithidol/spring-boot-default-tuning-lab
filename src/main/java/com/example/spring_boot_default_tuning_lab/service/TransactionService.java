package com.example.spring_boot_default_tuning_lab.service;

import com.example.spring_boot_default_tuning_lab.repository.TransactionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public void fetch(String status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        repository.findByStatusOrderByCreatedAtDesc(status, pageable);
    }
}
