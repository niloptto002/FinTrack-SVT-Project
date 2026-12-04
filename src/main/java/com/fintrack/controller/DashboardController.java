package com.fintrack.controller;

import com.fintrack.model.Transaction;
import com.fintrack.model.TransactionType;
import com.fintrack.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Controller
public class DashboardController {
    private final TransactionService service;
    public DashboardController(TransactionService service) { this.service = service; }

    @GetMapping("/")
    public String dashboard(Model model) {
        YearMonth month = YearMonth.now();
        LocalDate start = month.atDay(1), end = month.atEndOfMonth();
        BigDecimal income = service.total(TransactionType.INCOME, start, end);
        BigDecimal expense = service.total(TransactionType.EXPENSE, start, end);
        model.addAttribute("transactions", service.findAll());
        model.addAttribute("income", income);
        model.addAttribute("expense", expense);
        model.addAttribute("balance", income.subtract(expense));
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("incomeCount", service.findAll().stream().filter(t -> t.getType() == TransactionType.INCOME).count());
        model.addAttribute("expenseCount", service.findAll().stream().filter(t -> t.getType() == TransactionType.EXPENSE).count());
        return "dashboard";
    }

    @PostMapping("/transactions")
    public String create(@Valid @ModelAttribute Transaction transaction, BindingResult result, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            redirect.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return "redirect:/";
        }
        try { service.create(transaction); redirect.addFlashAttribute("success", "Transaction added successfully."); }
        catch (IllegalArgumentException ex) { redirect.addFlashAttribute("error", ex.getMessage()); }
        return "redirect:/";
    }

    @PostMapping("/transactions/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try { service.delete(id); redirect.addFlashAttribute("success", "Transaction deleted."); }
        catch (IllegalArgumentException ex) { redirect.addFlashAttribute("error", ex.getMessage()); }
        return "redirect:/";
    }
}
