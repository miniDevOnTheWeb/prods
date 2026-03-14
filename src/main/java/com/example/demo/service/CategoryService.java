package com.example.demo.service;

import com.example.demo.dto.CategoryRequest;
import com.example.demo.entity.Category;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

  private final CategoryRepository categoryRepository;

  public CategoryService(CategoryRepository categoryRepository) {
    this.categoryRepository = categoryRepository;
  }

  public Category createCategory(CategoryRequest request) {
    if (categoryRepository.existsByName(request.getName())) {
      throw new DuplicateResourceException("La categoría '" + request.getName() + "' ya existe");
    }

    Category category = new Category();
    category.setName(request.getName());
    category.setDescription(request.getDescription());

    return categoryRepository.save(category);
  }

  public Category getCategoryById(Long id) {
    return categoryRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
  }

  public List<Category> getAllCategories() {
    return categoryRepository.findAll();
  }

  public void deleteCategory(Long id) {
    Category category = categoryRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    categoryRepository.delete(category);
  }
}
