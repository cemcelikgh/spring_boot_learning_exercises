package com.cemcelik.relations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.relations.entity.Address;

public interface AddressRepository extends  JpaRepository<Address, Long> {
  
}
