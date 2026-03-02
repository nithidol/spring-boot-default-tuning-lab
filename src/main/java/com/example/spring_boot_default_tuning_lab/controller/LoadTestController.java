package com.example.spring_boot_default_tuning_lab.controller;

import com.example.spring_boot_default_tuning_lab.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoadTestController {

    private final TransactionService service;

    public LoadTestController(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/transactions")
    public void loadTest(
            @RequestParam(defaultValue = "SUCCESS") String status,
            @RequestParam(defaultValue = "50") int page,
            @RequestParam(defaultValue = "50") int size
    ) {
        service.fetch(status, page, size);
    }
}
