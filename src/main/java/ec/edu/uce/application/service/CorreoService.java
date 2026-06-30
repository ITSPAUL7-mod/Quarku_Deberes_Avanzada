package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Correo;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CorreoService {

    @MedirTiempo
    public void guardarCorreo(Correo correo) {

        System.out.println("-> Nombre del hilo CORREO: " + Thread.currentThread().getName());
        System.out.println("-> ID: " + Thread.currentThread().threadId());
        correo.persist();

    }
}
