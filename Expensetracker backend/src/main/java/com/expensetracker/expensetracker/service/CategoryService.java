package com.expensetracker.expensetracker.service;
import com.expensetracker.expensetracker.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    CategoryDto create(CategoryDto dto);

    List<CategoryDto> getAll();

    CategoryDto getById(Long id);

    void delete(Long id);
}

