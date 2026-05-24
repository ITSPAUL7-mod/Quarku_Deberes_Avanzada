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
        private ProfesorService profesorService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion a la base de datos POSTGRES!");
            /*
             * System.out.println("Creando un nuevo profesor...");
             * Profesor profesor = new Profesor();
             * profesor.setCedula("1727213456");
             * profesor.setFechaInicioLaboral(LocalDate.of(2023, 8, 15));
             * profesor.setGenero("M");
             * profesor.setNombrecompleto("Federico Hernandez");
             * profesor.setSalario(2750.0);
             * profesor.setTitulo("Licenciatura en Informatica");
             * profesorService.guardar(profesor);
             */

            System.out.println("Obteniendo los profesores registrados...");
            List<Profesor> profesores = profesorService.buscarProfesor();

            for (Profesor p : profesores) {

                System.out.println(p);

                System.out.println(
                        "----------------------");
            }

            System.out.println("Obteniendo profesores por Titulo...");
            List<Profesor> profesoresPorTitulo = profesorService.buscarProfesorPorTitulo("Licenciatura en Informatica");

            for (Profesor p : profesoresPorTitulo) {
                System.out.println(p);
                System.out.println("----------------------");
            }

            System.out.println("Obteniendo profesores por Salario...");
            List<Profesor> profesoresPorSalario = profesorService.buscarProfesorPorSalario(3000q.0);

            for (Profesor p : profesoresPorSalario) {
                System.out.println(p);
                System.out.println("----------------------");
            }

            return 0;
        }

    }
}
