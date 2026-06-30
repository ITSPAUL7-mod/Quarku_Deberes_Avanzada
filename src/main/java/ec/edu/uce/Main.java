package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.MatriculaService;
import ec.edu.uce.domain.model.Matricula;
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
        private MatriculaService ms;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo MAIN:" + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            Matricula m = new Matricula();
            m.setMateria("FISICA ");
            m.setFechaRegistro(LocalDate.now());

            ms.guardarMatricula(m);

            return 0;
        }
    }
}