package com.cemcelik.pagination_and_sorting.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.pagination_and_sorting.dto.PersonnelResponse;
import com.cemcelik.pagination_and_sorting.service.PersonnelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PersonnelController {
  private final PersonnelService personnelService;

  @GetMapping("/api/personnels")
  public Page<PersonnelResponse> getAllPersonnels(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size,
      @RequestParam(defaultValue = "id") String sortBy,
      @RequestParam(defaultValue = "acs") String sortDirection) {
    return personnelService.getAllPersonnels(page, size, sortBy, sortDirection);
  }
}
