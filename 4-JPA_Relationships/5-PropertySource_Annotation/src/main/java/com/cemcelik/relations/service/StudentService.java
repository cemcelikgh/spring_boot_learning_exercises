package com.cemcelik.relations.service;

import com.cemcelik.relations.dto.StudentResponseDto;

public interface StudentService {

  StudentResponseDto findStudentById(Long id);

}
