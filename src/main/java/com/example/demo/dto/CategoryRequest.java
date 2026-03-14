package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryRequest {

  @NotBlank(message = "El nombre de la categoría es obligatorio")
  @Size(max = 100, message = "El nombre no debe exceder 100 caracteres")
  private String name;

  @Size(max = 255, message = "La descripción no debe exceder 255 caracteres")
  private String description;

  public CategoryRequest() {
  }

  public CategoryRequest(String name, String description) {
    this.name = name;
    this.description = description;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }
}
