package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TarjetaService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.TarjetaAcceso;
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
        private ProfesorService profesorService;

        @Inject
        private TarjetaService ts;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion con la basee Postgres!!!");

            try {

                ts.añadirTarjeta(3);

                System.out.println("Tarjeta asignada correctamente");

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage() + "Ya Fue Asignada una tarjeta de acceso al usuario");

            }
            return 0;
        }
    }
}