package com.cemcelik.pagination_and_sorting.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.pagination_and_sorting.dto.response.DepartmentResponse;
import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;
import com.cemcelik.pagination_and_sorting.entity.Department;
import com.cemcelik.pagination_and_sorting.entity.Personnel;
import com.cemcelik.pagination_and_sorting.repository.PersonnelRepository;
import com.cemcelik.pagination_and_sorting.service.PersonnelService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonnelServiceImpl implements PersonnelService {
  private final PersonnelRepository personnelRepository;

  @Override
  @Transactional(readOnly = true)
  public Page<PersonnelResponse> getAllPersonnels(Pageable pageable) {
    Page<Personnel> personnels = personnelRepository.findAll(pageable);
    return personnels.map(this::convertToDTO);
  }

  private PersonnelResponse convertToDTO(Personnel personnel) {
    DepartmentResponse departmentResponse = convertDepartmentToDTO(personnel.getDepartment());
    return new PersonnelResponse(
        personnel.getId(),
        personnel.getFirstName(),
        personnel.getLastName(),
        departmentResponse);
  }

  private DepartmentResponse convertDepartmentToDTO(Department department) {
    if (department == null) {
      return null;
    }
    return new DepartmentResponse(
        department.getId(),
        department.getName(),
        department.getLocation());
  }
}
