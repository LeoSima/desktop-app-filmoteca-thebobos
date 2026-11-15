package com.filmotecathebobos.backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.filmotecathebobos.backend.dto.FilmeSugeridoResponseDTO;
import com.filmotecathebobos.backend.repository.FilmeSugeridoRepository;

@Service
public class FilmeSugeridoService {

    private final FilmeSugeridoRepository repository;

    public FilmeSugeridoService(FilmeSugeridoRepository repository) {
        this.repository = repository;
    }

    public List<FilmeSugeridoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(FilmeSugeridoResponseDTO::new)
                .collect(Collectors.toList());
    }
}
