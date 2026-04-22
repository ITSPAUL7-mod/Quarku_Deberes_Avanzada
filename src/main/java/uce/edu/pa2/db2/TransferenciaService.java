package uce.edu.pa2.db2;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TransferenciaService {

    @Inject
    private GenerarComprobante generador;

    @Inject
    private AuditoriaService auditoria;

    public void transferir(Transferencia t) {

        if (t.getMonto() <= 0) {
            System.out.println("Monto inválido");
            System.out.println("Por favor, ingrese un monto mayor a cero");
            return;
        }

        if (t.getOrigen().equals(t.getDestino())) {
            System.out.println("No se puede transferir a la misma cuenta");
            return;
        }

        String comprobante = generador.generar();

        System.out.println("=== TRANSFERENCIA ===");
        System.out.println("Origen: " + t.getOrigen());
        System.out.println("Destino: " + t.getDestino());
        System.out.println("Monto: $" + t.getMonto());
        System.out.println("Comprobante: " + comprobante);

        auditoria.registrar("N° de Comprobante: " + comprobante);
    }
}