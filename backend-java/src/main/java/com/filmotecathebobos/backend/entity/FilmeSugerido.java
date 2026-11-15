package com.filmotecathebobos.backend.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.*;;

@Entity
@Table(name = "filmes_sugeridos")
public class FilmeSugerido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "filme_sugerido_id")
    private Long id;

    @Column(name = "nome_filme", nullable = false, length = 255)
    private String nomeFilme;

    @Column(name = "discord_user_id", nullable = false, length = 255)
    private String discordUserId;

    @Column(name = "discord_user_username", nullable = false, length = 255)
    private String discordUserName;

    @Column(name = "data_sugestao", nullable = false)
    private OffsetDateTime dataSugestao;

    public FilmeSugerido() { }

    public FilmeSugerido(String nomeFilme, String discordUserId, String discordUserName, OffsetDateTime dataSugestao) {
        this.nomeFilme = nomeFilme;
        this.discordUserId = discordUserId;
        this.discordUserName = discordUserName;
        this.dataSugestao = dataSugestao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setNomeFilme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    public String getDiscordUserId() {
        return discordUserId;
    }

    public void setDiscordUserId(String discordUserId) {
        this.discordUserId = discordUserId;
    }

    public String getDiscordUserName() {
        return discordUserName;
    }

    public void setDiscordUserName(String discordUserName) {
        this.discordUserName = discordUserName;
    }

    public OffsetDateTime getDataSugestao() {
        return dataSugestao;
    }

    public void setDataSugestao(OffsetDateTime dataSugestao) {
        this.dataSugestao = dataSugestao;
    }
}
