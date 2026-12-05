package com.cemcelik.relations.service;

import java.util.List;

import com.cemcelik.relations.dto.EmployeeResponseDto;

public interface EmployeeService {

  List<EmployeeResponseDto> findAllEmployess();

}
