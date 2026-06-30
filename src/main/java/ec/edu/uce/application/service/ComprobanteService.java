package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Comprobante;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobanteService {

    @MedirTiempo
    public void guardarComprobante(Comprobante comprobante) {
        System.out.println("-> Nombre del hilo COMPROBANTE: " + Thread.currentThread().getName());
        System.out.println("-> ID: " + Thread.currentThread().threadId());
        comprobante.persist();

    }
}
