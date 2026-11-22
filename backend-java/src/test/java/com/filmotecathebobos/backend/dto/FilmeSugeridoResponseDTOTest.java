package com.filmotecathebobos.backend.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.OffsetDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.filmotecathebobos.backend.entity.FilmeSugerido;

public class FilmeSugeridoResponseDTOTest {

    @Test
    @DisplayName("Deve mapear todos os campos da entidade FilmeSugerido para o DTO")
    void deveMapearEntidadeParaDTO() {
        OffsetDateTime data = OffsetDateTime.parse("2026-11-22T03:20:00-03:00");

        FilmeSugerido entidade = new FilmeSugerido();
        entidade.setId(7L);
        entidade.setNomeFilme("Filme Teste");
        entidade.setDiscordUserId("123456789");
        entidade.setDiscordUserName(".user");
        entidade.setDataSugestao(data);

        FilmeSugeridoResponseDTO dto = new FilmeSugeridoResponseDTO(entidade);

        assertEquals(7L, dto.id());
        assertEquals("Filme Teste", dto.nomeFilme());
        assertEquals("123456789", dto.discordUserId());
        assertEquals(".user", dto.discordUserName());
        assertEquals(data, dto.dataSugestao());
    }
}
