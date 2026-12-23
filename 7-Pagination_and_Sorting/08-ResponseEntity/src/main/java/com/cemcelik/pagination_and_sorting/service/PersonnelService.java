package com.cemcelik.pagination_and_sorting.service;

import org.springframework.data.domain.Pageable;

import com.cemcelik.pagination_and_sorting.dto.response.PageResponse;
import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;

public interface PersonnelService {

  PageResponse<PersonnelResponse> getAllPersonnels(Pageable pageable);
}
