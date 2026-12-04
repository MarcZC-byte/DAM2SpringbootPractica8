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
                                "JOIN c.losFilms f" +
                                "",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaDos() {
        return entityManager
                .createQuery(
                        "SELECT c.nombre, COUNT(i) " +
                                "FROM Inscripcion i " +
                                "JOIN i.curso c " +
                                "GROUP BY c.nombre",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaTres() {
        return entityManager
                .createQuery(
                        "SELECT c.nombre, COUNT(i) " +
                                "FROM Inscripcion i " +
                                "JOIN i.curso c " +
                                "GROUP BY c.nombre",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaCuatro() {
        return entityManager
                .createQuery(
                        "SELECT c.nombre, COUNT(i) " +
                                "FROM Inscripcion i " +
                                "JOIN i.curso c " +
                                "GROUP BY c.nombre",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaCinco() {
        return entityManager
                .createQuery(
                        "SELECT c.nombre, COUNT(i) " +
                                "FROM Inscripcion i " +
                                "JOIN i.curso c " +
                                "GROUP BY c.nombre",
                        Object[].class)
                .getResultList();
    }

}