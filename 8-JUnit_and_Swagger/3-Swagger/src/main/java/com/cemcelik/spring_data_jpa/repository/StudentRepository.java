package com.cemcelik.spring_data_jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cemcelik.spring_data_jpa.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

  @Query("SELECT s FROM Student s WHERE LOWER(s.firstName) = LOWER(:name)") 
  List<Student> findByName(@Param("name") String name);

}
