package com.cemcelik.relations.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@NoArgsConstructor 
public class Customer {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private String name;

  @OneToOne 
  @JoinColumn(name = "address_id") 
  private Address address;

}
