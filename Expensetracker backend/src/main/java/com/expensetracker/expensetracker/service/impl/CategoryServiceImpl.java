package com.expensetracker.expensetracker.service.impl;
import com.expensetracker.expensetracker.dto.CategoryDto;
import com.expensetracker.expensetracker.entity.Category;
import com.expensetracker.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.expensetracker.repository.CategoryRepository;
import com.expensetracker.expensetracker.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;
    private final ModelMapper modelMapper;

    @Override
    public CategoryDto create(CategoryDto dto) {
        Category category = modelMapper.map(dto, Category.class);
        Category savedCategory = repo.save(category);

        return modelMapper.map(savedCategory, CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAll() {
        return repo.findAll().stream()
                .map(category -> modelMapper.map(category, CategoryDto.class))
                .toList();
    }

    @Override
    public CategoryDto getById(Long id) {
        Category category = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return modelMapper.map(category, CategoryDto.class);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
