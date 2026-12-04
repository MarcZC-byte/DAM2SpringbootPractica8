package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "films")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Films {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 12)
    private String episode;

    @Column(length = 30)
    private String title;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade =  CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losFilms")
    private Set<Characters> losCharacters = new HashSet<>();

    public void addCharacter(Characters c) {
        if (c != null && !losCharacters.contains(c)) {
            losCharacters.add(c);
            c.addFilms(this);
        }
    }

    @ToString.Exclude
    @OneToMany(
            mappedBy = "film",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Deaths> deaths = new ArrayList<>();

    public Films(String episode, String title) {
        this.episode = episode;
        this.title = title;
    }
}
