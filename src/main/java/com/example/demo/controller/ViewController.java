package com.example.demo.controller;

import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

	private final ProductService productService;

	public ViewController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/")
  public String home() {
    return "redirect:/auth/login";
  }

  @GetMapping("/dashboard")
  public String dashboard(Model model) {
		model.addAttribute("products", productService.getAllProducts());
    return "dashboard";
  }

  @GetMapping("/admin/panel")
  public String adminPanel() {
    return "admin/panel";
  }

  @GetMapping("/admin/users")
  public String adminUsers() {
    return "admin/users";
  }

  @GetMapping("/products/catalog")
  public String productCatalog() {
    return "products/catalog";
  }

  @GetMapping("/profile")
  public String userProfile() {
    return "user/profile";
  }

  @GetMapping("/error/403")
  public String accessDenied() {
    return "error/403";
  }
}
