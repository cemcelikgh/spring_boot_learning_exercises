package com.cemcelik.relations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.relations.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
  
}
