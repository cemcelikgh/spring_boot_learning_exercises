package com.cemcelik.rest_api_crud_requests.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cemcelik.rest_api_crud_requests.model.Student;

@Configuration 
public class StudentConfig {

  @Bean 
  public List<Student> studentList() {

    List<Student> students = new ArrayList<>();

    students.add(new Student(1L, "Cem", "Çelik", 33));
    students.add(new Student(2L, "Enes", "Bayram", 27));
    students.add(new Student(3L, "Ahmet", "Yılmaz", 35));

    return students;

  }

}
