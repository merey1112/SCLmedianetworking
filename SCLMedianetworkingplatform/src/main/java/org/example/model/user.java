package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class user { // название класса с маленькой
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    public user() {}
    public user(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
}