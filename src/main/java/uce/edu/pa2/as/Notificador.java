package uce.edu.pa2.as;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Notificador {

    public void enviar(String mensaje) {
        System.out.println("Notificación: " + mensaje);
    }
}