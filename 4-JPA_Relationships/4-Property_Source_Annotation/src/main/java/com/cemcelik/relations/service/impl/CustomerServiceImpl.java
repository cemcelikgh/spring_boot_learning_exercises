package com.cemcelik.relations.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cemcelik.relations.dto.AddressResponseDto;
import com.cemcelik.relations.dto.CustomerResponseDto;
import com.cemcelik.relations.entity.Customer;
import com.cemcelik.relations.repository.CustomerRepository;
import com.cemcelik.relations.service.CustomerService;

@Service 
public class CustomerServiceImpl implements CustomerService {

  private final CustomerRepository customerRepository;

  public CustomerServiceImpl(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @Override
  public CustomerResponseDto findCustomerById(Long id) {
    Optional<Customer> optionalCustomer = customerRepository.findById(id);
    if (optionalCustomer.isPresent()) {
      CustomerResponseDto customerResponseDto = new CustomerResponseDto();
      Customer customer = optionalCustomer.get();
      customerResponseDto.setId(customer.getId());
      customerResponseDto.setName(customer.getName());
      if (customer.getAddress() != null) {
        AddressResponseDto addressResponseDto = new AddressResponseDto();
        addressResponseDto.setId(customer.getAddress().getId());
        addressResponseDto.setLocation(customer.getAddress().getLocation());
        customerResponseDto.setAddress(addressResponseDto);
      }
      return customerResponseDto;
    }
    return new CustomerResponseDto();
  }
}
