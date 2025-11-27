package com.example.gamecrud.repository;

import com.example.gamecrud.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para operaciones CRUD.
 */
@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
}
