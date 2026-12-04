package com.marczc.dam2springbootpractica8.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "deaths")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Deaths {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_character", nullable = false)
    private Characters character;

    @ManyToOne
    @JoinColumn(name = "id_killer", nullable = false)
    private Characters killer;

    @ManyToOne
    @JoinColumn(name = "id_film", nullable = false)
    private Films film;

}
