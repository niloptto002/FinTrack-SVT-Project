package com.fintrack.service;

import com.fintrack.model.*;
import com.fintrack.repository.TransactionRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {
    @Mock TransactionRepository repository;
    @InjectMocks TransactionService service;

    private Transaction valid() {
        return new Transaction("Lunch", new BigDecimal("120.00"), TransactionType.EXPENSE, "Food", LocalDate.now());
    }

    @Test void createValidTransaction() {
        Transaction transaction = valid();
        when(repository.save(transaction)).thenReturn(transaction);
        assertSame(transaction, service.create(transaction));
        verify(repository).save(transaction);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100.50"})
    void rejectsZeroAndNegativeAmounts(String amount) {
        Transaction transaction = valid();
        transaction.setAmount(new BigDecimal(amount));
        assertThrows(IllegalArgumentException.class, () -> service.create(transaction));
        verify(repository, never()).save(any());
    }

    @ParameterizedTest
    @CsvSource({"0.01,true", "1.00,true", "999999.99,true", "0.00,false", "-0.01,false"})
    void amountEquivalencePartitions(String amount, boolean valid) {
        Transaction transaction = valid();
        transaction.setAmount(new BigDecimal(amount));
        if (valid) assertDoesNotThrow(() -> service.validateBusinessRules(transaction));
        else assertThrows(IllegalArgumentException.class, () -> service.validateBusinessRules(transaction));
    }

    @ParameterizedTest
    @MethodSource("dateBoundaries")
    void rejectsFutureDates(LocalDate date, boolean accepted) {
        Transaction transaction = valid();
        transaction.setDate(date);
        if (accepted) assertDoesNotThrow(() -> service.validateBusinessRules(transaction));
        else assertThrows(IllegalArgumentException.class, () -> service.validateBusinessRules(transaction));
    }
    static java.util.stream.Stream<Arguments> dateBoundaries() {
        return java.util.stream.Stream.of(
            Arguments.of(LocalDate.now().minusDays(1), true),
            Arguments.of(LocalDate.now(), true),
            Arguments.of(LocalDate.now().plusDays(1), false)
        );
    }

    @Test void rejectsNullDate() {
        Transaction transaction = valid(); transaction.setDate(null);
        assertThrows(IllegalArgumentException.class, () -> service.validateBusinessRules(transaction));
    }

    @Test void updateChangesExistingTransaction() {
        Transaction existing = valid();
        when(repository.findById(7L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        Transaction changed = new Transaction("Books", new BigDecimal("450"), TransactionType.EXPENSE, "Education", LocalDate.now());
        Transaction result = service.update(7L, changed);
        assertEquals("Books", result.getDescription());
        assertEquals(new BigDecimal("450"), result.getAmount());
        verify(repository).save(existing);
    }

    @Test void updateMissingTransactionThrows() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> service.update(99L, valid()));
        verify(repository, never()).save(any());
    }

    @Test void deleteExistingTransaction() {
        when(repository.existsById(2L)).thenReturn(true);
        assertDoesNotThrow(() -> service.delete(2L));
        verify(repository).deleteById(2L);
    }

    @Test void deleteMissingTransactionThrows() {
        when(repository.existsById(2L)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.delete(2L));
        verify(repository, never()).deleteById(anyLong());
    }

    @Test void transactionTypeMustExist() {
        Transaction transaction = valid(); transaction.setType(null);
        assertThrows(IllegalArgumentException.class, () -> service.validateBusinessRules(transaction));
    }

    @Test void validationCompletesWithinReasonableTime() {
        assertTimeout(java.time.Duration.ofMillis(500), () -> service.validateBusinessRules(valid()));
    }
}
