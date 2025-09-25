package com.erp.student.controller;

import com.erp.student.model.Fees;
import com.erp.student.model.Transactions;
import com.erp.student.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // -------- FEES --------
    @PostMapping("/fees")
    public Fees createFee(@RequestBody Fees fee) {
        return service.createFee(fee);
    }

    @GetMapping("/fees")
    public List<Fees> getAllFees() {
        return service.getAllFees();
    }

    @GetMapping("/fees/{id}")
    public Fees getFeeById(@PathVariable Long id) {
        return service.getFeeById(id).orElse(null);
    }

    // -------- TRANSACTIONS --------
    @PostMapping("/transactions")
    public Transactions createTransaction(@RequestBody Transactions txn) {
        return service.createTransaction(txn);
    }

    @GetMapping("/transactions")
    public List<Transactions> getAllTransactions() {
        return service.getAllTransactions();
    }
}
