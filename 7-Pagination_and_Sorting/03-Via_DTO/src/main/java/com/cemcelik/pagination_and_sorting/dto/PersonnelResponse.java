package com.cemcelik.pagination_and_sorting.dto;

public record PersonnelResponse(
    Long id,
    String firstName,
    String lastName,
    DepartmentResponse department) {

}
