package com.example.postgresql.repository;
import com.example.postgresql.entity.People;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeopleRepository extends JpaRepository<People, Integer> {
    // No need to define methods now, JpaRepository provides CRUD methods
}
