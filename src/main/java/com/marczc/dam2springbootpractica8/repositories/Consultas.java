package com.marczc.dam2springbootpractica8.repositories;

import com.marczc.dam2springbootpractica8.model.Planets;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class Consultas {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> consultaUno() {
        return entityManager
                .createQuery(
                        "SELECT c.name, p.name, f.title " +
                                "FROM Characters c " +
                                "JOIN c.elPlanet p " +
                                "JOIN c.losFilms f",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaDos() {
        return entityManager
                .createQuery(
                                "SELECT f.episode, a.affiliation, COUNT(a.id) " +
                                "FROM Films f " +
                                "JOIN f.losCharacters c " +
                                "JOIN c.losAffiliations a " +
                                "GROUP BY f.episode, a.affiliation ",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaTres() {
        return entityManager
                .createQuery(
                        "SELECT cm.name, ck.name, pm.name, pk.name, f.title " +
                                "FROM Deaths d " +
                                "JOIN d.killer ck " +
                                "JOIN d.character cm " +
                                "JOIN cm.elPlanet pm " +
                                "JOIN ck.elPlanet pk " +
                                "JOIN d.film f " +
                                "ORDER BY cm.name",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaCuatro() {
        return entityManager
                .createQuery(
                        "SELECT p.name, c.name, COUNT(f.title) " +
                                "FROM Planets p " +
                                "JOIN p.losCharacters c " +
                                "JOIN c.losFilms f " +
                                "GROUP BY p.name, c.name",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaCinco() {
        return entityManager
                .createQuery(
                        "SELECT f.episode, a.affiliation, COUNT(a.id) " +
                                "FROM Films f " +
                                "JOIN f.losCharacters c " +
                                "JOIN c.losAffiliations a " +
                                "GROUP BY f.episode, a.affiliation",
                        Object[].class)
                .getResultList();
    }

}