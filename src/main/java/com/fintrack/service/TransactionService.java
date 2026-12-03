package com.fintrack.service;

import com.fintrack.model.Transaction;
import com.fintrack.model.TransactionType;
import com.fintrack.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class TransactionService {
    private final TransactionRepository repository;
    public TransactionService(TransactionRepository repository) { this.repository = repository; }

    public Transaction create(Transaction transaction) {
        validateBusinessRules(transaction);
        return repository.save(transaction);
    }
    public Transaction update(Long id, Transaction updated) {
        Transaction existing = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
        validateBusinessRules(updated);
        existing.setDescription(updated.getDescription());
        existing.setAmount(updated.getAmount());
        existing.setType(updated.getType());
        existing.setCategory(updated.getCategory());
        existing.setDate(updated.getDate());
        return repository.save(existing);
    }
    @Transactional(readOnly = true)
    public List<Transaction> findAll() { return repository.findAllByOrderByDateDescIdDesc(); }
    @Transactional(readOnly = true)
    public Transaction findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
    }
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new IllegalArgumentException("Transaction not found");
        repository.deleteById(id);
    }
    @Transactional(readOnly = true)
    public BigDecimal total(TransactionType type, LocalDate start, LocalDate end) {
        return repository.findByTypeAndDateBetween(type, start, end).stream()
            .map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    @Transactional(readOnly = true)
    public List<Transaction> filter(LocalDate start, LocalDate end) {
        return repository.findByDateBetweenOrderByDateDesc(start, end);
    }
    public void validateBusinessRules(Transaction transaction) {
        if (transaction.getAmount() == null || transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");
        if (transaction.getDate() == null) throw new IllegalArgumentException("Date is required");
        if (transaction.getDate().isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Future-dated transactions are not allowed");
        if (transaction.getType() == null) throw new IllegalArgumentException("Transaction type is required");
    }
}
