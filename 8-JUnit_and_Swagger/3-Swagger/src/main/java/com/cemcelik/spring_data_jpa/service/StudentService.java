package com.cemcelik.spring_data_jpa.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cemcelik.spring_data_jpa.dto.StudentDto;
import com.cemcelik.spring_data_jpa.dto.StudentInsertUpdateDto;
import com.cemcelik.spring_data_jpa.entity.Student;
import com.cemcelik.spring_data_jpa.mapper.StudentMapper;
import com.cemcelik.spring_data_jpa.repository.StudentRepository;

@Service 
public class StudentService {

  private final StudentRepository studentRepository;
  private final StudentMapper studentMapper;

  public StudentService(
    StudentRepository studentRepository,
    StudentMapper studentMapper) {
    this.studentRepository = studentRepository;
    this.studentMapper = studentMapper;
  }

  public StudentDto saveStudent(StudentInsertUpdateDto dto) {

    Student student = studentMapper.toEntity(dto);

    Student savedStudent = studentRepository.save(student);

    return studentMapper.toDto(savedStudent);

  }

  public List<StudentDto> getAllStudents() {

    List<Student> students = studentRepository.findAll();

    List<StudentDto> studentDtos = new ArrayList<>();

    for (Student student : students) {

      StudentDto studentDto = studentMapper.toDto(student);

      studentDtos.add(studentDto);

    }

    return studentDtos;

  }

  public Optional<StudentDto> getStudentById(Long id) {

    Optional<Student> optionalStudent = studentRepository.findById(id);

    if (optionalStudent.isPresent()) {

      Student student = optionalStudent.get();

      StudentDto studentDto = studentMapper.toDto(student);

      return Optional.of(studentDto);

    }

    return Optional.empty();

  }

  public void deleteStudentById(Long id) {
    if (studentRepository.existsById(id)) {
      studentRepository.deleteById(id);
    }
  }

  public StudentDto updateStudentById(Long id, StudentInsertUpdateDto dto) {

    Optional<Student> optionalStudent = studentRepository.findById(id);

    if (optionalStudent.isPresent()) {

      Student student = optionalStudent.get();

      studentMapper.updateEntity(student, dto);

      Student updatedStudent = studentRepository.save(student);

      return studentMapper.toDto(updatedStudent);

    }

    return null;

  }

  public List<StudentDto> findStudentByName(String name) {

    List<Student> students = studentRepository.findByName(name);
    List<StudentDto> studentDtos = new ArrayList<>();

    for (Student student : students) {
      studentDtos.add(studentMapper.toDto(student));
    }

    return studentDtos;

  }

}
