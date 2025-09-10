package com.example.postgresql.service;

import com.example.postgresql.entity.School;
import com.example.postgresql.repository.SchoolRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolService {

    private final SchoolRepository schoolRepository;

    public SchoolService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    public School addSchool(School school) {
        return schoolRepository.save(school);
    }

    public List<School> getAllSchools() {
        return schoolRepository.findAll();
    }

    public Optional<School> getSchoolById(Integer id) {
        return schoolRepository.findById(id);
    }

    public void deleteSchool(Integer id) {
        schoolRepository.deleteById(id);
    }
}
