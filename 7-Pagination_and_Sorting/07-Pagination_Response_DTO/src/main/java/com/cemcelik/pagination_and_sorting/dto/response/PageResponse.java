package com.cemcelik.pagination_and_sorting.dto.response;

import java.util.List;

public record PageResponse<T>(
    List<T> content,
    int currentPage,
    int pageSize,
    int totalPage,
    long totalElements,
    boolean first,
    boolean last) {

}
