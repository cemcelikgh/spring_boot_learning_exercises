package com.cemcelik.pagination_and_sorting.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.pagination_and_sorting.dto.response.PageResponse;
import com.cemcelik.pagination_and_sorting.dto.response.PersonnelResponse;
import com.cemcelik.pagination_and_sorting.service.PersonnelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PersonnelController {
  private final PersonnelService personnelService;

  @GetMapping("/api/personnels")
  public ResponseEntity<PageResponse<PersonnelResponse>> getAllPersonnels(
      @PageableDefault(size = 5, sort = "firstName", direction = Sort.Direction.ASC) Pageable pageable) {
    return ResponseEntity.ok(personnelService.getAllPersonnels(pageable));
  }
}
