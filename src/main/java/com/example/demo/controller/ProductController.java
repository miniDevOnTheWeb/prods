package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @GetMapping
  public String listProducts() {
    return "products/list";
  }

  @GetMapping("/{id}")
  public String showProduct(@PathVariable Long id) {
    return "products/detail";
  }

  @GetMapping("/create-product")
  public String showCreateForm(Model model) {
    	model.addAttribute("product", new Product());
	  return "create-product";
  }

  @PostMapping("/create")
  public String createProduct(Model model, BindingResult result) {
	  if(result.hasErrors()) {
		  model.addAttribute("message", "Error al crear el producto");
		  return "create-product";
	  } else {
		  model.addAttribute("message", "Producto creado");
		  return "create-product";
	  }
  }

  @PostMapping("/{id}/delete")
  public String deleteProduct(@PathVariable Long id) {
    return "redirect:/products";
  }

  @GetMapping("/filter")
  public String filterProducts() {
    return "products/list";
  }
}
