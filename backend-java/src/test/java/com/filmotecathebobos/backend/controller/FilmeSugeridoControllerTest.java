package com.filmotecathebobos.backend.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.OffsetDateTime;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.filmotecathebobos.backend.dto.FilmeSugeridoResponseDTO;
import com.filmotecathebobos.backend.exception.GlobalExceptionHandler;
import com.filmotecathebobos.backend.service.FilmeSugeridoService;

@WebMvcTest(FilmeSugeridoController.class)
@Import(GlobalExceptionHandler.class)
class FilmeSugeridoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FilmeSugeridoService service;

    @Test
    @DisplayName("Deve retornar 200 OK com os parâmetros padrão ao listar filmes")
    void deveListarFilmesComParametrosPadrao() throws Exception {
        FilmeSugeridoResponseDTO dto = new FilmeSugeridoResponseDTO(
            3L,
            "Filme Teste",
            "123456789",
            ".user",
            OffsetDateTime.parse("2026-11-22T03:17:00-03:00")
        );

        Page<FilmeSugeridoResponseDTO> pageMock = new PageImpl<>(
            List.of(dto),
            PageRequest.of(0, 20),
            1
        );

        when(service.listarComFiltroEPaginacao(null, 0, 20, "id", "asc"))
            .thenReturn(pageMock);

        mockMvc.perform(get("/api/filmes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].id").value(3))
            .andExpect(jsonPath("$.content[0].nomeFilme").value("Filme Teste"))
            .andExpect(jsonPath("$.content[0].discordUserName").value(".user"))
            .andExpect(jsonPath("$.totalElements").value(1));

        verify(service, times(1))
            .listarComFiltroEPaginacao(null, 0, 20, "id", "asc");
    }

    @Test
    @DisplayName("Deve repassar filtro, paginação e ordenação customizados para o service")
    void deveRepassarParametrosCustomizados() throws Exception {
        when(service.listarComFiltroEPaginacao("Filme Teste", 2, 5, "nome", "desc"))
            .thenReturn(Page.empty());

        mockMvc.perform(get("/api/filmes")
            .param("nome", "Filme Teste")
            .param("page", "2")
            .param("size", "5")
            .param("sortBy", "nome")
            .param("direction", "desc"))
            .andExpect(status().isOk());

        verify(service, times(1))
            .listarComFiltroEPaginacao("Filme Teste", 2, 5, "nome", "desc");
    }

    @Test
    @DisplayName("Deve retornar 500 estruturado pelo GlobalExceptionHandler quando ocorrer erro inesperado")
    void deveRetornarErroPadronizadoEmCasoDeExcecao() throws Exception {
        when(service.listarComFiltroEPaginacao(any(), anyInt(), anyInt(), anyString(), anyString()))
            .thenThrow(new RuntimeException("Falha ao consultar o banco"));

        mockMvc.perform(get("/api/filmes"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.status").value(500))
            .andExpect(jsonPath("$.error").value("Erro interno no servidor"))
            .andExpect(jsonPath("$.message").value("Falha ao consultar o banco"))
            .andExpect(jsonPath("$.timestamp").exists());
    }
}
