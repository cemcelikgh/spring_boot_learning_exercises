package com.cemcelik.rest_api_crud_requests.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cemcelik.rest_api_crud_requests.model.Student;

@Repository 
public class StudentRepository {

  @Autowired 
  private List<Student> students;

  public List<Student> findAll() {
    return students;
  }

}
