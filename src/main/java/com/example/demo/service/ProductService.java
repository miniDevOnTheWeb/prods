package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

  private final ProductRepository productRepository;
  private final CategoryRepository categoryRepository;

  public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
    this.productRepository = productRepository;
    this.categoryRepository = categoryRepository;
  }

  public ProductResponse createProduct(ProductRequest request) {
    Category category = null;
    if (request.getCategoryId() != null) {
      category = categoryRepository.findById(request.getCategoryId())
          .orElseThrow(() -> new ResourceNotFoundException("Categoría", request.getCategoryId()));
    }

    Product product = new Product();
    product.setName(request.getName());
    product.setDescription(request.getDescription());
    product.setPrice(request.getPrice());
    product.setStock(request.getStock());
    product.setImageUrl(request.getImageUrl());
    product.setCategory(category);
    product.setActive(true);

    Product saved = productRepository.save(product);
    return mapToResponse(saved);
  }

  public void deleteProduct(Long id) {
    Product product = productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    productRepository.delete(product);
  }

  public ProductResponse getProductById(Long id) {
    Product product = productRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    return mapToResponse(product);
  }

  public List<ProductResponse> getAllProducts() {
    return productRepository.findAll().stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  public List<ProductResponse> getActiveProducts() {
    return productRepository.findByActiveTrue().stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  public List<ProductResponse> filterProducts(String name, Long categoryId,
      BigDecimal minPrice, BigDecimal maxPrice) {
    List<Product> products;

    if (name != null && !name.isEmpty() && categoryId != null) {
      products = productRepository.findByNameContainingIgnoreCaseAndCategoryId(name, categoryId);
    } else if (name != null && !name.isEmpty()) {
      products = productRepository.findByNameContainingIgnoreCase(name);
    } else if (categoryId != null) {
      products = productRepository.findByCategoryId(categoryId);
    } else if (minPrice != null && maxPrice != null) {
      products = productRepository.findByPriceBetween(minPrice, maxPrice);
    } else {
      products = productRepository.findAll();
    }

    return products.stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  // ==================== Mapper ====================

  private ProductResponse mapToResponse(Product product) {
    ProductResponse response = new ProductResponse();
    response.setId(product.getId());
    response.setName(product.getName());
    response.setDescription(product.getDescription());
    response.setPrice(product.getPrice());
    response.setStock(product.getStock());
    response.setImageUrl(product.getImageUrl());
    response.setActive(product.isActive());
    response.setCreatedAt(product.getCreatedAt());

    if (product.getCategory() != null) {
      response.setCategoryName(product.getCategory().getName());
      response.setCategoryId(product.getCategory().getId());
    }

    return response;
  }
}
