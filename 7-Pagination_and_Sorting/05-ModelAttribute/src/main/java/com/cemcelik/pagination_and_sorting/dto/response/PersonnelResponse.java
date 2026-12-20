package com.cemcelik.pagination_and_sorting.dto.response;

public record PersonnelResponse(
    Long id,
    String firstName,
    String lastName,
    DepartmentResponse department) {

}
