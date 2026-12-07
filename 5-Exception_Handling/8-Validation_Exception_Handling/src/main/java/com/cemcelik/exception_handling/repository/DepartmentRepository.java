package com.cemcelik.exception_handling.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.exception_handling.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
  
}
