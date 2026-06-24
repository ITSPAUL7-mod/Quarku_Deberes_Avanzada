package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.CuentaService;
import ec.edu.uce.application.service.TransferenciaService;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        TransferenciaService ts;

        @Inject
        CuentaService cs;

        @Override
        public int run(String... args) {

            System.out.println("Conexión a la base de datos POSTGRES!");

            Integer idOrigen = 2;
            Integer idDestino = 1;

            BigDecimal monto = new BigDecimal("500.00");

            System.out.println("Cuentas antes de transferencia");

            System.out.println(cs.buscarCuenta(idOrigen));
            System.out.println(cs.buscarCuenta(idDestino));

            try {

                ts.envio(idOrigen, idDestino, monto);

                System.out.println("Transferencia realizada correctamente");

            } catch (RuntimeException e) {

                System.out.println("Error saldo insuficiente: " + e.getMessage());

            }

            System.out.println("Cuentas después de transferencia");

            System.out.println(cs.buscarCuenta(idOrigen));
            System.out.println(cs.buscarCuenta(idDestino));

            return 0;
        }
    }
}