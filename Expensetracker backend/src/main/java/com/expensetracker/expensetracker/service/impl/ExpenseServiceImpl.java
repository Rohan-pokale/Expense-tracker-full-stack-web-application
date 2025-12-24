package com.expensetracker.expensetracker.service.impl;
import com.expensetracker.expensetracker.dto.ExpenseDto;
import com.expensetracker.expensetracker.entity.Category;
import com.expensetracker.expensetracker.entity.Expense;
import com.expensetracker.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.expensetracker.repository.CategoryRepository;
import com.expensetracker.expensetracker.repository.ExpenseRepository;
import com.expensetracker.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepo;
    private final CategoryRepository categoryRepo;
    private final ModelMapper modelMapper;

    @Override
    public ExpenseDto addExpense(ExpenseDto dto) {
        Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Expense expense = modelMapper.map(dto, Expense.class);
        expense.setCategory(category);
        expense.setId(null);
        Expense savedExpense = expenseRepo.save(expense);

        ExpenseDto savedDto = modelMapper.map(savedExpense, ExpenseDto.class);
        savedDto.setCategoryId(savedExpense.getCategory().getId());
        return savedDto;
    }

    @Override
    public Page<ExpenseDto> getAllExpenses(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return expenseRepo.findAll(pageable)
                .map(expense -> {
                    ExpenseDto dto = modelMapper.map(expense, ExpenseDto.class);
                    dto.setCategoryId(expense.getCategory().getId());
                    return dto;
                });
    }

    @Override
    public Page<ExpenseDto> filterByDate(LocalDate start, LocalDate end, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return expenseRepo.findByDateBetween(start, end, pageable)
                .map(expense -> {
                    ExpenseDto dto = modelMapper.map(expense, ExpenseDto.class);
                    dto.setCategoryId(expense.getCategory().getId());
                    return dto;
                });
    }

    @Override
    public List<Object[]> categorySummary() {
        return expenseRepo.getCategoryWiseTotal();
    }

    @Override
    public Double monthlySummary(int month, int year) {
        return expenseRepo.getMonthlyTotal(month, year);
    }
}
