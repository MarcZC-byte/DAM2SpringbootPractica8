package com.marczc.dam2springbootpractica8.test;

import com.marczc.dam2springbootpractica8.model.Planets;
import com.marczc.dam2springbootpractica8.repositories.Consultas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.List;


@Component
public class TestPractica8 {

    private static final Logger mylog = LoggerFactory.getLogger(TestPractica8.class);
    private final Consultas consultas;

    public TestPractica8(Consultas consultas) {
        this.consultas = consultas;
    }

    @Transactional
    public void ejecutar(){
        for (Object[] fila : consultas.consultaUno()) {
            System.out.println("Personaje: "+ fila[0] +", Planeta: "+fila[1]+", Pelicula: " + fila[2]);
        }
        consultas.consultaDos().forEach(System.out::println);
        consultas.consultaTres().forEach(System.out::println);
        consultas.consultaCuatro().forEach(System.out::println);
        consultas.consultaCinco().forEach(System.out::println);


    }
}
