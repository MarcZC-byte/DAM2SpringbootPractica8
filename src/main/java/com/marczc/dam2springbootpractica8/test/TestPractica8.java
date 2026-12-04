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
        System.out.println("Consulta 1");
        for (Object[] fila : consultas.consultaUno()) {
            System.out.println("Personaje: "+ fila[0] +", Planeta: "+fila[1]+", Pelicula: " + fila[2]);
        }
        System.out.println("Consulta 2");
        for (Object[] fila : consultas.consultaDos()) {
            System.out.println(fila[0] +": Afiliacion: "+fila[1]+", Num miembros: " + fila[2]);
        }
        System.out.println("Consulta 3");
        for (Object[] fila : consultas.consultaTres()) {
            System.out.println("Nombre Muerto: "+ fila[0] +", Nombre Asesino: "+fila[1]+", Planeta del muerto: " + fila[2]+", Planeta del asesino: " + fila[3]+", Titulo Pelicula: " + fila[4]);
        }
        System.out.println("Consulta 4");
        for (Object[] fila : consultas.consultaCuatro()) {
            System.out.println("Planeta: "+ fila[0] +", Character: "+fila[1]+", Num pelis sale: " + fila[2]);
        }
        System.out.println("Consulta 5");
        for (Object[] fila : consultas.consultaCinco()) {
            System.out.println(fila[0] +": Affiliation: "+fila[1]+", Num muertos: " + fila[2]);
        }
    }
}
