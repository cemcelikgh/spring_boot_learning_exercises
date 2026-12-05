package com.cemcelik.relations.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.CustomerResponseDto;
import com.cemcelik.relations.service.CustomerService;

@RestController 
@RequestMapping("/customers") 
public class CustomerController {

  private final CustomerService customerService;

  public CustomerController(CustomerService customerService) {
    this.customerService = customerService;
  }

  @GetMapping("/{id}") 
  public ResponseEntity<CustomerResponseDto> findCustomerById(@PathVariable Long id) {
    CustomerResponseDto customerResponseDto = customerService.findCustomerById(id);
    if (customerResponseDto == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(customerResponseDto);
  }

}
