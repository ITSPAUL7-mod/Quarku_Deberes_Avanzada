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

            System.out.println("Conexión a la base de datos POSTGRES!");

            System.out.println("\nConsultar Profesores por Criteria API Query...");

            List<Profesor> profesores = profesorService.seleccionarProfesoresCriteria();

            for(Profesor p: profesores){
                System.err.println(p);

            }

            System.out.println("Consultar por Nombre Criteria API Query");

            List<Profesor> profesor1 = profesorService.seleccionarPorNombreCriteria("Juan Perez");

            for(Profesor p : profesor1){
                System.out.println(p);
            }

            System.out.println("Consulta Dinamica Criteria APIQuery");
            
            List<Profesor> profesor2 = profesorService.selecionarPorDinamico("Juan Perez",null);

            for(Profesor p: profesor2){

                System.out.println(p);
            }
            return 0;
        }
    }
}