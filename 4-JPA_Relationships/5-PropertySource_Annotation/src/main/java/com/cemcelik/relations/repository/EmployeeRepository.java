package com.cemcelik.relations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.relations.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  
}
