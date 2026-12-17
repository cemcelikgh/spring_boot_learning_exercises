package com.cemcelik.pagination_and_sorting.service;

import org.springframework.data.domain.Page;

import com.cemcelik.pagination_and_sorting.entity.Personnel;

public interface PersonnelService {
  Page<Personnel> getAllPersonnels(int page, int size);
}
