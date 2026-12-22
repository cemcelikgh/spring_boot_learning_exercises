package com.cemcelik.pagination_and_sorting.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;

public interface PersonnelService {

  Page<PersonnelResponse> getAllPersonnels(Pageable pageable);
}
