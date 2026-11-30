package com.cemcelik.rest_api_crud_requests.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cemcelik.rest_api_crud_requests.model.Student;
import com.cemcelik.rest_api_crud_requests.repository.StudentRepository;

@Service 
public class StudentService {

  @Autowired 
  private StudentRepository studentRepository;

  public List<Student> getAllStudents() {
    return  studentRepository.findAll();
  }

  public Student getStudentByid(Long id) {
    return studentRepository.findById(id);
  }

  public List<Student> getStudentsByNameAndSurname(String name, String surname) {
    return studentRepository.findByNameAndSurname(name, surname);
  }

  public Student addStudent(Student student) {
    return studentRepository.save(student);
  }

  public Student updateStudent(Student student) {
    return studentRepository.update(student);
  }

  public boolean deleteStudentById(Long id) {
    return studentRepository.deleteById(id);
  }

}
