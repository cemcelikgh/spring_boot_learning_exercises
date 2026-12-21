package com.cemcelik.pagination_and_sorting.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.pagination_and_sorting.dto.request.PersonnelPageRequest;
import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;
import com.cemcelik.pagination_and_sorting.service.PersonnelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PersonnelController {
  private final PersonnelService personnelService;

  @GetMapping("/api/personnels")
  public Page<PersonnelResponse> getAllPersonnels(
      @ModelAttribute PersonnelPageRequest request) {
    return personnelService.getAllPersonnels(
        request.getPage(),
        request.getSize(),
        request.getSortBy(),
        request.getSortDirection());
  }
}
