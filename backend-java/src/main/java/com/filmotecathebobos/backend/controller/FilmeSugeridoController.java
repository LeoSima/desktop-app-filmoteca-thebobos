package com.filmotecathebobos.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmotecathebobos.backend.dto.FilmeSugeridoResponseDTO;
import com.filmotecathebobos.backend.service.FilmeSugeridoService;

@RestController
@RequestMapping("/api/filmes")
@CrossOrigin(origins = "*")
public class FilmeSugeridoController {

    private final FilmeSugeridoService service;

    public FilmeSugeridoController(FilmeSugeridoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<FilmeSugeridoResponseDTO>> listarTodos() {
        List<FilmeSugeridoResponseDTO> filmes = service.listarTodos();
        
        return ResponseEntity.ok(filmes);
    }
}
