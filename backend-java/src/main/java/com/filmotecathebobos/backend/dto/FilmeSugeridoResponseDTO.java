package com.filmotecathebobos.backend.dto;

import java.time.OffsetDateTime;

import com.filmotecathebobos.backend.entity.FilmeSugerido;

public record FilmeSugeridoResponseDTO(
    Long id,
    String nomeFilme,
    String discordUserId,
    String discordUserName,
    OffsetDateTime dataSugestao
) {
    public FilmeSugeridoResponseDTO(FilmeSugerido filme) {
        this(
            filme.getId(),
            filme.getNomeFilme(),
            filme.getDiscordUserId(),
            filme.getDiscordUserName(),
            filme.getDataSugestao()
        );
    }
}
