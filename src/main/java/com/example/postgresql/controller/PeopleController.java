package com.example.postgresql.controller;

import com.example.postgresql.entity.People;
import com.example.postgresql.service.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/people")
public class PeopleController {

    private final PeopleService peopleService;

    @Autowired
    public PeopleController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    // Get all people
    @GetMapping
    public List<People> getAllPeople() {
        return peopleService.getAllPeople();
    }

    // Get a person by id
    @GetMapping("/{id}")
    public ResponseEntity<People> getPersonById(@PathVariable Integer id) {
        Optional<People> person = peopleService.getPersonById(id);
        return person.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // Add a new person
    @PostMapping
    public People addPerson(@RequestBody People person) {
        return peopleService.addPerson(person);
    }

    // Delete a person by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Integer id) {
        if (peopleService.getPersonById(id).isPresent()) {
            peopleService.deletePerson(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
