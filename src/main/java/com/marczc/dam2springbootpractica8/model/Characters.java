package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Entity
@Table(name = "characters")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Characters {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String name;

    @Column
    private Integer height;

    @Column
    private Float mass;

    @Column(name = "hair_color")
    private String hairColor;

    @Column(name = "skin_color")
    private String skinColor;

    @Column(name = "eye_color")
    private String eyeColor;

    @Column(name = "birth_year")
    private String birthYear;

    @Column
    private String gender;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "planet_id",
            foreignKey = @ForeignKey(name = "FK_Characters_Planets")
    )
    private Planets elPlanet;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "updated_date")
    private Date updatedDate;

    @Column
    private String url;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_affiliations",
            joinColumns = {
                    @JoinColumn(
                            name = "id_character",
                            foreignKey = @ForeignKey(name = "FK_CHARACTER_AFFILIATION"))
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "id_affiliation",
                            foreignKey = @ForeignKey(name = "FK_AFFILIATION"))
            }
    )
    private Set<Affiliations> losAffiliations = new HashSet<>();

    public void addAffiliation(Affiliations a) {
        if (a != null && !losAffiliations.contains(a)) {
            losAffiliations.add(a);
            a.addCharacter(this);
        }
    }

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_films",
            joinColumns = {
                    @JoinColumn(
                            name = "id_character",
                            foreignKey = @ForeignKey(name = "FK_CHARACTER_FILM"))
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "id_film",
                            foreignKey = @ForeignKey(name = "FK_FILM"))
            }
    )
    private Set<Films> losFilms = new HashSet<>();

    public void addFilms(Films f) {
        if (f != null && !losFilms.contains(f)) {
            losFilms.add(f);
            f.addCharacter(this);
        }
    }

    @ToString.Exclude
    @OneToMany(
            mappedBy = "character",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Deaths> deathsChar = new ArrayList<>();


    @ToString.Exclude
    @OneToMany(
            mappedBy = "killer",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Deaths> deathsKiller = new ArrayList<>();

    public Characters(String name, int height, Float mass, String hairColor, String skinColor, String eyeColor, String birthYear, String gender) {
        this.name = name;
        this.height = height;
        this.mass = mass;
        this.hairColor = hairColor;
        this.skinColor = skinColor;
        this.eyeColor = eyeColor;
        this.birthYear = birthYear;
        this.gender = gender;
    }
}
