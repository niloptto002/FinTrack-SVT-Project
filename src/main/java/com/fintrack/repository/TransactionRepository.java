package com.fintrack.repository;
import com.fintrack.model.Transaction;
import com.fintrack.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findAllByOrderByDateDescIdDesc();
    List<Transaction> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    List<Transaction> findByTypeAndDateBetween(TransactionType type, LocalDate start, LocalDate end);
}
