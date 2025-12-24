package com.expensetracker.expensetracker.mapper;

import com.expensetracker.expensetracker.dto.ExpenseDto;
import com.expensetracker.expensetracker.entity.Category;
import com.expensetracker.expensetracker.entity.Expense;

public class ExpenseMapper {

    public static ExpenseDto toDto(Expense expense) {
        return new ExpenseDto(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getDate(),
                expense.getCategory().getId(),
                expense.getCategory().getName()
        );
    }

    public static Expense toEntity(ExpenseDto dto, Category category) {
        return new Expense(
                dto.getId(),
                dto.getTitle(),
                dto.getAmount(),
                dto.getDate(),
                category
        );
    }
}
