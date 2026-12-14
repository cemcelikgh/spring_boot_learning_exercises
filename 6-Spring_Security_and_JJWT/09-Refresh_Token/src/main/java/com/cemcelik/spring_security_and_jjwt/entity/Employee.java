package com.cemcelik.spring_security_and_jjwt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "employees") 
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Employee {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private String fullName;

  @ManyToOne(fetch = FetchType.LAZY) 
  @JoinColumn(name = "department_id") 
  private Department department;

}
