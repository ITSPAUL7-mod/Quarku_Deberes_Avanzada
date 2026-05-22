package ec.edu.uce;

import java.time.LocalDate;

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
 
    public static class App implements QuarkusApplication   {
       
       @Inject
       private EstudianteService estudianteService;
       @Inject
       private ProfesorService profesorService;
        @Override
        public int run(String... args) throws Exception {
            
            System.out.println("Conexion a la base de datos POSTGRES!");

            Profesor profesor = new Profesor();
            profesor.setNombre("Sebastian");
            profesor.setApellido("Cordova");
            profesor.setFechaInicioLaboral(LocalDate.of(2018, 10, 20));
            profesor.setGenero("M");

            //Metodo Guardar
            //System.out.println("Guardando un nuevo Profesor...");
            //profesorService.guardar(profesor);

            //Metodo Buscar por ID
            //System.out.println("Buscando Profesor por ID...");
            //System.out.println(profesorService.buscarPorId(1).toString());

            //Metodo Actualizar
            System.out.println("Actualizar los Datos por ID...");
            Profesor profesor2 = this.profesorService.buscarPorId(1);
            profesor2.setApellido("Aguas");
            this.profesorService.actualizar(profesor2);

            //Metodo Eliminar
            //System.out.println("Eliminar Profesor por ID...");
            //this.profesorService.eliminar(1);
            

            return 0;
        }
   
       
    }
}
 