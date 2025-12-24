package com.expensetracker.expensetracker.controller;
import com.expensetracker.expensetracker.dto.ExpenseDto;
import com.expensetracker.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin("*")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping
    public ExpenseDto add(@RequestBody ExpenseDto dto) {
        return service.addExpense(dto);
    }

    @GetMapping
    public Object getAll(@RequestParam int page,
                         @RequestParam int size,
                         @RequestParam String sortBy) {
        return service.getAllExpenses(page, size, sortBy);
    }

    @GetMapping("/filter")
    public Object filter(@RequestParam LocalDate start,
                         @RequestParam LocalDate end,
                         @RequestParam int page,
                         @RequestParam int size) {
        return service.filterByDate(start, end, page, size);
    }

    @GetMapping("/category-summary")
    public Object categorySummary() {
        return service.categorySummary();
    }

    @GetMapping("/monthly-summary")
    public Double monthlySummary(@RequestParam int month,
                                 @RequestParam int year) {
        return service.monthlySummary(month, year);
    }
}
