package com.cemcelik.relations.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@NoArgsConstructor 
public class Home {
  
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY) 
  private Long id;

  private BigDecimal price;

  @OneToMany 
  @JoinTable(inverseJoinColumns = @JoinColumn(name = "room_id")) 
  private List<Room> rooms = new ArrayList<>();

}
