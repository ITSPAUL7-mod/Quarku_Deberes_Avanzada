package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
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
        private EstudianteService estudianteService;
        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");

            
            System.out.println("\nBusca profesores por género (NamedQuery):");

            List<Profesor> profesores = profesorService.consultarPorGenero("M");

            for (Profesor e : profesores) {
                System.out.println(e);
            }

            // TypedQuery
            System.out.println("\nBusca profesores por género (TypedQuery):");

            List<Profesor> profesoresTyped = profesorService.consultarPorGeneroTyped("F");

            for (Profesor e : profesoresTyped) {
                System.out.println(e);
            }

            System.out.println("\nBuscar profesores por rango de fechas:");

            LocalDate fechaInicio = LocalDate.of(2017, 1, 1);
            LocalDate fechaFin = LocalDate.of(2020, 12, 31);

            List<Profesor> profesoresPorFecha = profesorService.consultarPorFechas(fechaInicio, fechaFin);

            for (Profesor e : profesoresPorFecha) {
                System.out.println(e);
            }

            System.out.println("\nContar Profesores...");

            Long profesoresc = profesorService.consultarContador();
            
            System.out.println(profesoresc);
            return 0;
        }
    }
}