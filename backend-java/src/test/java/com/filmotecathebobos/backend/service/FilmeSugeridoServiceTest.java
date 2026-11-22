package com.filmotecathebobos.backend.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.OffsetDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.filmotecathebobos.backend.dto.FilmeSugeridoResponseDTO;
import com.filmotecathebobos.backend.entity.FilmeSugerido;
import com.filmotecathebobos.backend.repository.FilmeSugeridoRepository;

@ExtendWith(MockitoExtension.class)
public class FilmeSugeridoServiceTest {

    @Mock
    private FilmeSugeridoRepository repository;

    @InjectMocks
    private FilmeSugeridoService service;

    private FilmeSugerido filmeExemplo;

    @BeforeEach
    void setUp() {
        filmeExemplo = new FilmeSugerido();
        filmeExemplo.setId(3L);
        filmeExemplo.setNomeFilme("Filme Teste");
        filmeExemplo.setDiscordUserId("123456789");
        filmeExemplo.setDiscordUserName(".user");
        filmeExemplo.setDataSugestao(OffsetDateTime.parse("2026-11-22T02:33:00-03:00"));
    }

    @Test
    @DisplayName("Deve listar todos os filmes paginados quandoo filtro estiver vazio")
    void deveListarTodosQuandoFiltroVazio() {
        Page<FilmeSugerido> paginaMock = new PageImpl<>(List.of(filmeExemplo));
        when(repository.findAll(any(Pageable.class))).thenReturn(paginaMock);

        Page<FilmeSugeridoResponseDTO> resultado = service.listarComFiltroEPaginacao(
            "   ", 0, 20, "id", "asc"
        );

        assertEquals(1, resultado.getTotalElements());
        assertEquals("Filme Teste", resultado.getContent().get(0).nomeFilme());
        assertEquals(".user", resultado.getContent().get(0).discordUserName());

        verify(repository, times(1)).findAll(any(Pageable.class));
        verify(repository, never()).findByNomeFilmeContainingIgnoreCase(any(), any());
    }

    @Test
    @DisplayName("Deve filtrar por nome e aplicar ordenação por nomeFilme DESC")
    void deveFiltrarPorNomeEOrdenarPorNomeDesc() {
        Page<FilmeSugerido> paginaMock = new PageImpl<>(List.of(filmeExemplo));
        when(repository.findByNomeFilmeContainingIgnoreCase(eq("Filme Teste"), any(Pageable.class)))
            .thenReturn(paginaMock);

        ArgumentCaptor<Pageable> pageableCaptor = ArgumentCaptor.forClass(Pageable.class);

        Page<FilmeSugeridoResponseDTO> resultado = service.listarComFiltroEPaginacao(
            "Filme Teste", 1, 5, "nome", "desc"
        );

        verify(repository).findByNomeFilmeContainingIgnoreCase(eq("Filme Teste"), pageableCaptor.capture());

        Pageable pageableEnviado = pageableCaptor.getValue();
        assertEquals(1, pageableEnviado.getPageNumber());
        assertEquals(5, pageableEnviado.getPageSize());

        Sort.Order order = pageableEnviado.getSort().getOrderFor("nomeFilme");
        assertNotNull(order);
        assertEquals(Sort.Direction.DESC, order.getDirection());
        assertEquals(3L, resultado.getContent().get(0).id());
    }

    @Test
    @DisplayName("Deve mapear ordenação por data para dataSugestao ASC")
    void deveMapearPorOrdenacaoData() {
        Page<FilmeSugerido> paginaMock = new PageImpl<>(List.of(filmeExemplo));
        when(repository.findAll(any(Pageable.class))).thenReturn(paginaMock);

        ArgumentCaptor<Pageable> pageableCaptor = ArgumentCaptor.forClass(Pageable.class);

        service.listarComFiltroEPaginacao(null, 0, 20, "data", "asc");

        verify(repository).findAll(pageableCaptor.capture());
        Sort.Order order = pageableCaptor.getValue().getSort().getOrderFor("dataSugestao");
        assertNotNull(order);
        assertEquals(Sort.Direction.ASC, order.getDirection());
    }
}
