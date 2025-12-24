package com.expensetracker.expensetracker.mapper;
import com.expensetracker.expensetracker.dto.CategoryDto;
import com.expensetracker.expensetracker.entity.Category;

public class CategoryMapper {

    public static CategoryDto toDto(Category category) {
        return new CategoryDto(category.getId(), category.getName());
    }

    public static Category toEntity(CategoryDto dto) {
        return new Category(dto.getId(), dto.getName());
    }
}
