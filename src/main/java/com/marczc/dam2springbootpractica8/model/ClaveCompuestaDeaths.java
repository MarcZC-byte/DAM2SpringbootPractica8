package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.ToString;

//NO se usa al final
@Data
@ToString
@Embeddable
public class ClaveCompuestaDeaths {
    private Long idCharacter;
    private Long idKiller;
    private Long idFilm;
}