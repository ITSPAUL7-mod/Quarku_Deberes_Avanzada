package uce.edu.pa2.db2;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        TransferenciaService service;

        @Override
        public int run(String... args) {

            System.out.println("Iniciando aplicación...");
            System.out.println("Realizando transferencias...");
            System.out.println("=================================");
            Transferencia t1 = new Transferencia("Paul Aguas", "Emily Aguas", 10);
            service.transferir(t1);
            Transferencia t2 = new Transferencia("Nelly Rodriguez", "Paul Aguas", 200);
            service.transferir(t2);
            System.out.println("=================================");

            return 0;
        }
    }
}