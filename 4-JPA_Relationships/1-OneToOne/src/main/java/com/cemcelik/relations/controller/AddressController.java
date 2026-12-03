package com.cemcelik.relations.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.AddressResponseDto;
import com.cemcelik.relations.service.impl.AddressServiceImpl;

@RestController 
@RequestMapping("/addresses") 
public class AddressController {

  private final AddressServiceImpl addressService;

  public AddressController(AddressServiceImpl addressService) {
    this.addressService = addressService;
  }

  @GetMapping("/{id}") 
  public ResponseEntity<AddressResponseDto> findAddressById(@PathVariable  Long id) {
    AddressResponseDto addressResponseDto = addressService.findAddressById(id);
    if (addressResponseDto == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(addressResponseDto);
  }

}
