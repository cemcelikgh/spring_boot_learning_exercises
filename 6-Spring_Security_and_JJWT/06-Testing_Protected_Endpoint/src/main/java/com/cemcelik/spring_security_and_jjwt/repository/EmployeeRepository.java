package com.cemcelik.spring_security_and_jjwt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.spring_security_and_jjwt.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  
}
