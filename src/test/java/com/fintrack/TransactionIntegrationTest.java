package com.fintrack;

import com.fintrack.model.*;
import com.fintrack.repository.TransactionRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TransactionIntegrationTest {
    @Autowired TransactionRepository repository;

    @Test void repositoryPersistsAndReadsTransaction() {
        Transaction saved = repository.save(new Transaction("Salary", new BigDecimal("25000"), TransactionType.INCOME, "Salary", LocalDate.now()));
        Transaction loaded = repository.findById(saved.getId()).orElseThrow();
        assertEquals("Salary", loaded.getDescription());
        assertEquals(new BigDecimal("25000.00"), loaded.getAmount());
        assertEquals(TransactionType.INCOME, loaded.getType());
    }

    @Test void repositoryFiltersByTypeAndDateRange() {
        repository.save(new Transaction("Pay", new BigDecimal("1000"), TransactionType.INCOME, "Salary", LocalDate.now()));
        repository.save(new Transaction("Tea", new BigDecimal("50"), TransactionType.EXPENSE, "Food", LocalDate.now()));
        var result = repository.findByTypeAndDateBetween(TransactionType.EXPENSE, LocalDate.now().minusDays(1), LocalDate.now().plusDays(1));
        assertEquals(1, result.size());
        assertEquals("Tea", result.get(0).getDescription());
    }
}
