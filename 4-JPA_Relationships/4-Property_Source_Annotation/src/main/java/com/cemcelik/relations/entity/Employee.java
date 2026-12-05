package com.cemcelik.relations.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@NoArgsConstructor 
public class Employee {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private String fullName;

  @ManyToOne 
  private Department department;

}
