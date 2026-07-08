package com.uce.edu.pa2.api.as;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.uce.edu.pa2.api.as.application.service.AuditoriaService;
import com.uce.edu.pa2.api.as.application.service.EstudianteService;
import com.uce.edu.pa2.api.as.domain.model.Auditoria;
import com.uce.edu.pa2.api.as.domain.model.Estudiante;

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
        private AuditoriaService auditoriaService;
  
        @Override
        public int run(String... args) throws Exception {
            System.out.println("conexion exitosa");
            Estudiante e = new Estudiante();
            e.setNombre("Paul");
            e.setApellido("Aguas");
            e.setGenero("M");
            e.setFechaNacimiento(LocalDate.now());

            //Metodo para guardarq
            //this.estudianteService.guardar(e);

            this.estudianteService.buscarPorId(1);
            
            //Metodo para actualizar 

            //Estudiante e1 = new Estudiante();
            //e1.setNombre("Sebastian");
            //this.estudianteService.actualizar(e1);


            //Buscar por ID
            Auditoria a1 = new Auditoria();
            a1.setArgumentos("Auditoria Buscar");
            a1.setTiempoEjecucionMs(Long.valueOf(15));
            a1.setFechaHoraEjecucion(LocalDateTime.now());
            a1.setNombreMetodo("Metodo Buscar");
            this.auditoriaService.guardar(a1);

            //Metodo para eliminar estudiante por id
            //this.estudianteService.eliminar(1);

            
            return 0;
        }
    
        
    }
}
