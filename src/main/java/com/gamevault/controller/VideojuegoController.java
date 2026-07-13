package com.gamevault.controller;

import com.gamevault.model.Videojuego;
import com.gamevault.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
@CrossOrigin("*")
public class VideojuegoController {

    @Autowired
    private VideojuegoService service;

    @GetMapping
    public List<Videojuego> listar() {
        return service.listar();
    }

    @PostMapping
    public Videojuego guardar(@RequestBody Videojuego videojuego) {
        return service.guardar(videojuego);
    }
}