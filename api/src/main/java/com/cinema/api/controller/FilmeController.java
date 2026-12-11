package com.cinema.api.controller;

import com.cinema.api.entities.Filme;
import com.cinema.api.repository.FilmeRepository;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeRepository filmeRepository;

    public FilmeController(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    @GetMapping
    public List<Filme> listarTodos() {
        return filmeRepository.findAll();
    }

    @PostMapping
    public Filme cadastrar(@RequestBody Filme filme) {
        return filmeRepository.save(filme);
    }
}