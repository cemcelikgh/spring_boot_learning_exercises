package com.cemcelik.rest_api_crud_requests.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
public class Student {

  private Long id;
  private String name;
  private String surname;
  private int age;

}
