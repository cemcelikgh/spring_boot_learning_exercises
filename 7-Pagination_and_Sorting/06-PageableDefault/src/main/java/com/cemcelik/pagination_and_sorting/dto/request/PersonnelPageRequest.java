package com.cemcelik.pagination_and_sorting.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonnelPageRequest {
  private int page = 0;
  private int size = 5;
  private String sortBy = "firstName";
  private String sortDirection = "asc";
}
