package com.example.postgresql.service;

import com.example.postgresql.entity.People;
import com.example.postgresql.repository.PeopleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeopleService {

    private final PeopleRepository peopleRepository;

    public PeopleService(PeopleRepository peopleRepository) {
        this.peopleRepository = peopleRepository;
    }

    public People addPerson(People person) {
        return peopleRepository.save(person);
    }

    public void deletePerson(Integer id) {
        peopleRepository.deleteById(id);
    }

    public List<People> getAllPeople() {
        return peopleRepository.findAll();
    }

    public Optional<People> getPersonById(Integer id) {
        return peopleRepository.findById(id);
    }

}
