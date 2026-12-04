package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "affiliations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Affiliations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 255)
    private String affiliation;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade =  CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losAffiliations")
    private Set<Characters> losCharacters = new HashSet<>();

    public void addCharacter(Characters c) {
        if (c != null && !losCharacters.contains(c)) {
            losCharacters.add(c);
            c.addAffiliation(this);
        }
    }

    public Affiliations(String affiliation) {
        this.affiliation = affiliation;
    }
}
