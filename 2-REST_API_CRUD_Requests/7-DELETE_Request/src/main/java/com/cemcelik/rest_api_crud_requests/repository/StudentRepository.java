package com.cemcelik.rest_api_crud_requests.repository;

import java.util.ArrayList;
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

  public Student findById(Long id) {

    if (id == null) {
      return null;
    }

    for (Student student : students) {
      if (student.getId().equals(id)) {
        return student;
      }
    }

    return null;

  }

  public List<Student> findByNameAndSurname(String name, String surname) {

    List<Student> filteredStudents = new ArrayList<>();

    for (Student student : students) {

      if (name != null && !student.getName().equalsIgnoreCase(name)) {
        continue;
      }

      if (surname != null && !student.getSurname().equalsIgnoreCase(surname)) {
        continue;
      }

      filteredStudents.add(student);

    }

    return filteredStudents;

  }

  public Student save(Student student) {
    students.add(student);
    return student;
  }

  public Student update(Student updatedStudent) {

    for (Student student : students) {

      if (student.getId().equals(updatedStudent.getId())) {

        student.setName(updatedStudent.getName());
        student.setSurname(updatedStudent.getSurname());
        student.setAge(updatedStudent.getAge());

        return student;

      }

    }

    return null;

  }

  public boolean deleteById(Long id) {

    for (Student student : students) {

      if (student.getId().equals(id)) {

        students.remove(student);

        return true;

      }

    }

    return false;

  }

}
