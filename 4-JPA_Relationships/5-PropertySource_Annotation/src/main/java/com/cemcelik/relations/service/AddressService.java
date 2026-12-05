package com.cemcelik.relations.service;

import com.cemcelik.relations.dto.AddressResponseDto;

public interface AddressService {

  AddressResponseDto findAddressById(Long id);

}
