package com.filmotecathebobos.backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.filmotecathebobos.backend.dto.FilmeSugeridoResponseDTO;
import com.filmotecathebobos.backend.entity.FilmeSugerido;
import com.filmotecathebobos.backend.repository.FilmeSugeridoRepository;

@Service
public class FilmeSugeridoService {

    private final FilmeSugeridoRepository repository;

    public FilmeSugeridoService(FilmeSugeridoRepository repository) {
        this.repository = repository;
    }

    public Page<FilmeSugeridoResponseDTO> listarComFiltroEPaginacao(
        String nome, int page, int size, String sortBy, String direction
    ) {
        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
            ? Sort.Direction.DESC
            : Sort.Direction.ASC;

        String campoOrdenacao = switch (sortBy) {
            case "nome" -> "nomeFilme";
            case "data" -> "dataSugestao";
            default -> "id";
        };

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, campoOrdenacao));
        Page<FilmeSugerido> paginaEntidades;

        if (nome != null && !nome.isBlank()) {
            paginaEntidades = repository.findByNomeFilmeContainingIgnoreCase(nome, pageable);
        } else {
            paginaEntidades = repository.findAll(pageable);
        }

        return paginaEntidades.map(FilmeSugeridoResponseDTO::new);
    }
}
