package com.cemcelik.relations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.relations.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
