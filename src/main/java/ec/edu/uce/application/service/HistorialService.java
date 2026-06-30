package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Historial;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class HistorialService {

    @MedirTiempo
    public void guardarHistorial(Historial historial) {

        System.out.println("-> Nombre del hilo HISTORIAL: " + Thread.currentThread().getName());
        System.out.println("-> ID: " + Thread.currentThread().threadId());
        historial.persist();

    }
}
