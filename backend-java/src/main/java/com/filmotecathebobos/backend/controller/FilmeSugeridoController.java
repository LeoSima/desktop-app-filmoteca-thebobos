package com.filmotecathebobos.backend.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    public ResponseEntity<Page<FilmeSugeridoResponseDTO>> listarFilmes(
        @RequestParam(required = false) String nome,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size,
        @RequestParam(defaultValue ="id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction
    ) {
        Page<FilmeSugeridoResponseDTO> filmesPaginados = service.listarComFiltroEPaginacao(
            nome, page, size, sortBy, direction
        );

        return ResponseEntity.ok(filmesPaginados);
    }
}
