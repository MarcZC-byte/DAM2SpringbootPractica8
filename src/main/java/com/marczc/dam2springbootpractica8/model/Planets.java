package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigInteger;
import java.util.*;

@Entity
@Table(name = "planets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Planets {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String name;

    @Column(name = "rotation_period")
    private Integer rotationPeriod;

    @Column(name = "orbital_period")
    private Integer orbitalPeriod;

    @Column
    private Integer diameter;

    @Column
    private String climate;

    @Column
    private String gravity;

    @Column
    private String terrain;

    @Column(name = "surface_water")
    private String surfaceWater;

    @Column
    private BigInteger population;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "updated_date")
    private Date updatedDate;

    @Column
    private String url;

    @OneToMany (
            mappedBy = "elPlanet",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Characters> losCharacters = new ArrayList<>();

    public void addCharacters(Characters l) {
        if (!losCharacters.contains(l)) {
            losCharacters.add(l);
            l.setElPlanet(this);
        }
    }

    public void removeCharacters(Characters l) {
        if (losCharacters.contains(l)) {
            losCharacters.remove(l);
            l.setElPlanet(null);
        }
    }


    public Planets(String name, int rotationPeriod, int orbitalPeriod, int diameter, String climate, String gravity, String terrain, String surfaceWater, BigInteger population) {
        this.name = name;
        this.rotationPeriod = rotationPeriod;
        this.orbitalPeriod = orbitalPeriod;
        this.diameter = diameter;
        this.climate = climate;
        this.gravity = gravity;
        this.terrain = terrain;
        this.surfaceWater = surfaceWater;
        this.population = population;
    }
}
