package com.cemcelik.relations.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@ConfigurationProperties(prefix = "city") 
public class CityProperties {

  private String name;

  private String region;

  private int areaKm2;

  private int licensePlateCode;

}
