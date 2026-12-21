package com.cemcelik.pagination_and_sorting.service;

import org.springframework.data.domain.Page;

import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;

public interface PersonnelService {

  Page<PersonnelResponse> getAllPersonnels(
      int page,
      int size,
      String sortBy,
      String sortDirection);
}
