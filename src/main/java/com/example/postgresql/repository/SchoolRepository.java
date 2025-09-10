package com.example.postgresql.repository;

import com.example.postgresql.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepository extends JpaRepository<School, Integer> {
    // Add custom query methods if needed
}
