package com.example.gamecrud.service;

import com.example.gamecrud.model.Game;
import com.example.gamecrud.repository.GameRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que maneja la lógica del negocio para los juegos.
 */
@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public List<Game> findAll() {
        return repository.findAll();
    }

    public Optional<Game> findById(Long id) {
        return repository.findById(id);
    }

    public Game create(Game game) {
        return repository.save(game);
    }

    public Game update(Long id, Game gameDetails) {
        return repository.findById(id)
                .map(game -> {
                    game.setName(gameDetails.getName());
                    game.setCategory(gameDetails.getCategory());
                    game.setReleaseYear(gameDetails.getReleaseYear());
                    return repository.save(game);
                })
                .orElseThrow(() -> new IllegalArgumentException("Game not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
