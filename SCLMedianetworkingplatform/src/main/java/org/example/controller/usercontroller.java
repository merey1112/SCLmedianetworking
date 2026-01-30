package org.example.controller;

import org.example.model.user;
import org.example.repository.userrepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class usercontroller { // всё с маленькой
    private final userrepository repository;

    public usercontroller(userrepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<user> getAll() {
        return repository.findAll();
    }
}