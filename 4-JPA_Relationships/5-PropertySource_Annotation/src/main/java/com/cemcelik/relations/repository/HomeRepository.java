package com.cemcelik.relations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.relations.entity.Home;

public interface HomeRepository extends JpaRepository<Home, Long> {
  
}
