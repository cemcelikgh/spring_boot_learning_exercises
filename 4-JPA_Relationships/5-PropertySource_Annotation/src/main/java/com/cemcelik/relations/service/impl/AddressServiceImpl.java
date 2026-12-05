package com.cemcelik.relations.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cemcelik.relations.dto.AddressResponseDto;
import com.cemcelik.relations.entity.Address;
import com.cemcelik.relations.repository.AddressRepository;
import com.cemcelik.relations.service.AddressService;

@Service 
public class AddressServiceImpl implements AddressService {

  private final AddressRepository addressRepository;

  public AddressServiceImpl(AddressRepository addressRepository) {
    this.addressRepository = addressRepository;
  }

  public AddressResponseDto findAddressById(Long id) {
    Optional<Address> optionalAddress = addressRepository.findById(id);
    if (optionalAddress.isPresent()) {
      Address address = optionalAddress.get();
      AddressResponseDto addressResponseDto = new AddressResponseDto();
      addressResponseDto.setId(address.getId());
      addressResponseDto.setLocation(address.getLocation());
      return addressResponseDto;
    }
    return null;
  }
}
