package com.example.demo.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductRequest {

  @NotBlank(message = "El nombre del producto es obligatorio")
  @Size(max = 150, message = "El nombre no debe exceder 150 caracteres")
  private String name;

  @Size(max = 500, message = "La descripción no debe exceder 500 caracteres")
  private String description;

  @NotNull(message = "El precio es obligatorio")
  @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
  private BigDecimal price;

  @NotNull(message = "El stock es obligatorio")
  @Min(value = 0, message = "El stock no puede ser negativo")
  private Integer stock;

  private Long categoryId;

  private String imageUrl;

  public ProductRequest() {
  }

  public ProductRequest(String name, String description, BigDecimal price, Integer stock, Long categoryId,
      String imageUrl) {
    this.name = name;
    this.description = description;
    this.price = price;
    this.stock = stock;
    this.categoryId = categoryId;
    this.imageUrl = imageUrl;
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

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

  public Long getCategoryId() {
    return categoryId;
  }

  public void setCategoryId(Long categoryId) {
    this.categoryId = categoryId;
  }

  public String getImageUrl() {
    return imageUrl;
  }

  public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
  }
}
