package com.cemcelik.pagination_and_sorting.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.pagination_and_sorting.entity.Personnel;

public interface PersonnelRepository extends JpaRepository<Personnel, Long> {

  @Override
  @EntityGraph(attributePaths = { "department" })
  Page<Personnel> findAll(Pageable pageable);
}
