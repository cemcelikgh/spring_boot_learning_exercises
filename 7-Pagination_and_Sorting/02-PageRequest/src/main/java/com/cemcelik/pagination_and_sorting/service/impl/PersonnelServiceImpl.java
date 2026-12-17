package com.cemcelik.pagination_and_sorting.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.cemcelik.pagination_and_sorting.entity.Personnel;
import com.cemcelik.pagination_and_sorting.repository.PersonnelRepository;
import com.cemcelik.pagination_and_sorting.service.PersonnelService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonnelServiceImpl implements PersonnelService {
  private final PersonnelRepository personnelRepository;

  @Override
  public Page<Personnel> getAllPersonnels(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return personnelRepository.findAll(pageable);
  }
}
