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
        private TransferenciaService ts;

        @Inject
        private CuentaService cs;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");

            System.out.println("Cuentas antes de transferencia");
            var c1 = cs.buscarCuenta(1);
            var c2 = cs.buscarCuenta(2);
            System.out.println(c1);
            System.out.println(c2);

            Integer idOrigen = 1;
            Integer idDestino = 2;
            BigDecimal monto = new BigDecimal("100.00");

            ts.envio(idOrigen,
                    idDestino,
                    monto);

            System.out.println("Transferencia realizada");
            System.out.println("Cuentas despues de la transferencia");
            var c3 = cs.buscarCuenta(1);
            var c4 = cs.buscarCuenta(2);
            System.out.println(c3);
            System.out.println(c4);


            return 0;
        }
    }
}