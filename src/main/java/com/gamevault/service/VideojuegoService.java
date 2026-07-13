package com.gamevault.service;

import com.gamevault.model.Videojuego;
import com.gamevault.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository repository;

    // Listar
    public List<Videojuego> listar() {
        return repository.findAll();
    }

    // Guardar
    public Videojuego guardar(Videojuego videojuego) {
        return repository.save(videojuego);
    }
}