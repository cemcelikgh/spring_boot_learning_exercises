package com.cemcelik.relations.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.relations.dto.CourseResponseDto;
import com.cemcelik.relations.dto.StudentResponseDto;
import com.cemcelik.relations.entity.Course;
import com.cemcelik.relations.entity.Student;
import com.cemcelik.relations.repository.StudentRepository;
import com.cemcelik.relations.service.StudentService;

@Service 
public class StudentServiceImpl implements StudentService {

  private final StudentRepository studentRepository;

  public StudentServiceImpl(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  @Override 
  @Transactional(readOnly = true) 
  public StudentResponseDto findStudentById(Long id) {
    Optional<Student> studentOptional = studentRepository.findById(id);
    if (studentOptional.isPresent()) {
      Student student = studentOptional.get();
      StudentResponseDto studentResponseDto = new StudentResponseDto();
      BeanUtils.copyProperties(student, studentResponseDto);
      List<Course> courses = student.getCourses();
      List<CourseResponseDto> courseResponseDtos = new ArrayList<>();
      for (Course course : courses) {
        CourseResponseDto courseResponseDto = new CourseResponseDto();
        BeanUtils.copyProperties(course, courseResponseDto);
        courseResponseDtos.add(courseResponseDto);
      }
      studentResponseDto.setCourses(courseResponseDtos);
      return studentResponseDto;
    }
    return null;
  }

}
