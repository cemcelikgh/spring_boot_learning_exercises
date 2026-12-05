package com.cemcelik.relations.service;

import com.cemcelik.relations.dto.CustomerResponseDto;

public interface CustomerService {

  CustomerResponseDto findCustomerById(Long id);

}
