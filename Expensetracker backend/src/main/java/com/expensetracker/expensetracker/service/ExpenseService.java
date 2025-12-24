package com.expensetracker.expensetracker.service;
import com.expensetracker.expensetracker.dto.ExpenseDto;
import org.springframework.data.domain.Page;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

    ExpenseDto addExpense(ExpenseDto dto);

    Page<ExpenseDto> getAllExpenses(int page, int size, String sortBy);

    List<Object[]> categorySummary();

    Double monthlySummary(int month, int year);

    Page<ExpenseDto> filterByDate(LocalDate start, LocalDate end, int page, int size);
}
