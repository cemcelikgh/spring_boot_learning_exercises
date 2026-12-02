package com.cemcelik.spring_data_jpa.mapper;

import org.springframework.stereotype.Component;

import com.cemcelik.spring_data_jpa.dto.StudentDto;
import com.cemcelik.spring_data_jpa.dto.StudentInsertUpdateDto;
import com.cemcelik.spring_data_jpa.entity.Student;

@Component 
public class StudentMapper {

  public StudentDto toDto(Student student) {

    StudentDto studentDto = new StudentDto();

    studentDto.setFirstName(student.getFirstName());
    studentDto.setLastName(student.getLastName());

    return studentDto;

  }

  public Student toEntity(StudentInsertUpdateDto dto) {

    Student student = new Student();

    student.setFirstName(dto.getFirstName());
    student.setLastName(dto.getLastName());
    student.setBirthDate(dto.getBirthDate());

    return student;

  }

  public void updateEntity(Student student, StudentInsertUpdateDto dto) {

    student.setFirstName(dto.getFirstName());
    student.setLastName(dto.getLastName());
    student.setBirthDate(dto.getBirthDate());

  }

}
