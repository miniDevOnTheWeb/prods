package com.example.demo.controller;

import com.example.demo.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @GetMapping("/login")
  public String showLogin() {
    return "login";
  }

  @GetMapping("/register")
  public String showRegister() {
    return "auth/register";
  }

  @PostMapping("/register")
  public String register() {
    // TODO: Implementar lógica de registro usando authService.register()
    return "redirect:/auth/login";
  }
}
