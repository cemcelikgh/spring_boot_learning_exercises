package com.cemcelik.spring_security_and_jjwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
  @GetMapping("/summary")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<String> getSummary() {
    return ResponseEntity.ok("Admin report summary");
  }
}
