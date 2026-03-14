package com.example.demo.controller;

import com.example.demo.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

  private final CategoryService categoryService;

  public CategoryController(CategoryService categoryService) {
    this.categoryService = categoryService;
  }

  @GetMapping
  public String listCategories() {
    // TODO: Implementar listado de categorías usando
    // categoryService.getAllCategories()
    return "categories/list";
  }

  @GetMapping("/create")
  public String showCreateForm() {
    // TODO: Implementar formulario de creación de categoría
    return "categories/create";
  }

  @PostMapping("/create")
  public String createCategory() {
    // TODO: Implementar creación usando categoryService.createCategory()
    return "redirect:/categories";
  }

  @PostMapping("/{id}/delete")
  public String deleteCategory(@PathVariable Long id) {
    // TODO: Implementar eliminación usando categoryService.deleteCategory(id)
    return "redirect:/categories";
  }
}
