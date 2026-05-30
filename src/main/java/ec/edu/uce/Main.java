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

            System.out.println("\nConsultar Profesores por Native Query...");

            List<Profesor> profesoresNombre = profesorService.seleccionarPorNombreCompletoNative("Maria");

            for (Profesor p : profesoresNombre) {
                System.out.println(p);
            }

            System.out.println("\nBuscar por cedula por Native Query...");

            List<Profesor> profesoresCedula = profesorService.seleccionarPorCedulaNative("1727213456");

            for (Profesor p : profesoresCedula) {
                System.out.println(p);
            }

            System.out.println("\nBuscar por salario por Native Query...");

            List<Profesor> profesoresSalario = profesorService.seleccionarPorSalarioNative(3500.0);

            for (Profesor p : profesoresSalario) {
                System.out.println(p);
            }


            return 0;
        }
    }
}