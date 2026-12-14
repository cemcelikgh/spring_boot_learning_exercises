package com.cemcelik.spring_security_and_jjwt.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "departments") 
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Department {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private String name;

  private String location;

  @OneToMany(mappedBy = "department") 
  private List<Employee> employees = new ArrayList<>();

}
