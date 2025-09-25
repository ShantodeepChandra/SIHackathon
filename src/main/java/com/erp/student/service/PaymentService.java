package com.erp.student.service;

import com.erp.student.model.Fees;
import com.erp.student.model.Transactions;
import com.erp.student.repository.FeeRepository;
import com.erp.student.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final FeeRepository feeRepository;
    private final TransactionRepository transactionRepository;

    public PaymentService(FeeRepository feesRepository, TransactionRepository transactionsRepository) {
        this.feeRepository = feesRepository;
        this.transactionRepository = transactionsRepository;
    }

    // ---------- FEES ----------
    public Fees createFee(Fees fee) {
        // calculate net payable after discount
        if (fee.getDiscountApplied() == null) {
            fee.setDiscountApplied(0.0);
        }
        fee.setNetPayable(fee.getTotalAmount() - fee.getDiscountApplied());
        fee.setStatus("Pending");
        return feeRepository.save(fee);
    }

    public List<Fees> getAllFees() {
        return feeRepository.findAll();
    }

    public Optional<Fees> getFeeById(Long id) {
        return feeRepository.findById(id);
    }

    // ---------- TRANSACTIONS ----------
    public Transactions createTransaction(Transactions txn) {
        // update fee status after transaction
        Fees fee = feeRepository.findById(txn.getFeeId())
                .orElseThrow(() -> new RuntimeException("Fee not found"));

        txn.setStatus("Success");
        Transactions saved = transactionRepository.save(txn);

        double totalPaid = transactionRepository.findAll().stream()
                .filter(t -> t.getFeeId().equals(fee.getFeeId()) && "Success".equals(t.getStatus()))
                .mapToDouble(Transactions::getAmountPaid)
                .sum();

        if (totalPaid >= fee.getNetPayable()) {
            fee.setStatus("Paid");
        } else if (totalPaid > 0) {
            fee.setStatus("Partial");
        }
        feeRepository.save(fee);

        return saved;
    }

    public List<Transactions> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
