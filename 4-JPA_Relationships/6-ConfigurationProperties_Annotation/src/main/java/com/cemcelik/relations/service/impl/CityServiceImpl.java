package com.cemcelik.relations.service.impl;

import org.springframework.stereotype.Service;

import com.cemcelik.relations.config.CityProperties;
import com.cemcelik.relations.dto.CityResponseDto;
import com.cemcelik.relations.service.CityService;

@Service 
public class CityServiceImpl implements CityService {

  private final CityProperties cityProperties;

  public CityServiceImpl(CityProperties cityProperties) {
    this.cityProperties = cityProperties;
  }

  @Override
  public CityResponseDto showCityInfo() {
    CityResponseDto cityResponseDto = new CityResponseDto();
    cityResponseDto.setName(cityProperties.getName());
    cityResponseDto.setRegion(cityProperties.getRegion());
    cityResponseDto.setAreaKm2(cityProperties.getAreaKm2());
    cityResponseDto.setLicensePlateCode(cityProperties.getLicensePlateCode());
    return cityResponseDto;
  }

}
