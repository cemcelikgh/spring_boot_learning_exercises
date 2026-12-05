package com.cemcelik.relations.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.cemcelik.relations.dto.CityResponseDto;
import com.cemcelik.relations.service.CityService;

@Service 
public class CityServiceImpl implements CityService {

  @Value("${city.name}") 
  private String name;

  @Value("${city.region}") 
  private String region;

  @Value("${city.area-km2}") 
  private int areaKm2;

  @Value("${city.license-plate-code}")
  private int licensePlateCode;

  @Override
  public CityResponseDto showCityInfo() {
    CityResponseDto cityResponseDto = new CityResponseDto();
    cityResponseDto.setName(name);
    cityResponseDto.setRegion(region);
    cityResponseDto.setAreaKm2(areaKm2);
    cityResponseDto.setLicensePlateCode(licensePlateCode);
    return cityResponseDto;
  }

}
