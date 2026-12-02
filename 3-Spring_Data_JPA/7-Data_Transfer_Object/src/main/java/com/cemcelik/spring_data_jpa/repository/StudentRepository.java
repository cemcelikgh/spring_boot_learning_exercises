package com.cemcelik.spring_data_jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.spring_data_jpa.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
  
}
