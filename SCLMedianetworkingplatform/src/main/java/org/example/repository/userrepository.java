package org.example.repository;

import org.example.model.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userrepository extends JpaRepository<user, Long> { // всё с маленькой
}