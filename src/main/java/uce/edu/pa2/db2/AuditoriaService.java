package uce.edu.pa2.db2;

import jakarta.inject.Singleton;

@Singleton
public class AuditoriaService {

    public void registrar(String mensaje) {
        System.out.println("AUDITORIA: " + mensaje);
    }
}
