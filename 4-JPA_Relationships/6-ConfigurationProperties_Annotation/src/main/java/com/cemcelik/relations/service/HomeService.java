package com.cemcelik.relations.service;

import com.cemcelik.relations.dto.HomeResponseDto;

public interface HomeService {

  HomeResponseDto findHomeById(Long id);

}
