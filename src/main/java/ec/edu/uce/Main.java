package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TarjetaService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Materia;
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
        private ProfesorService ps;


        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexion con la basee Postgres!!!");

            Profesor p = new Profesor();
            p.setCedula("1727675432");
            p.setGenero("M");
            p.setNombrecompleto("Jose Luis Perreira");
            p.setFechaInicioLaboral(LocalDate.of(2020, 12, 10));
            p.setSalario(3500.0);
            p.setTitulo("Ingeniero Fisico Cuantico");

            Materia m = new Materia();
            m.setNombre("Fisica");
            m.setCreditos(3);
            m.setProfesor(p);

            Materia m2 = new Materia();
            m2.setNombre("Fisica II");
            m2.setCreditos(3);
            m2.setProfesor(p);


            List<Materia> materias = new ArrayList<>();

            materias.add(m);
            materias.add(m2);

            p.setMaterias(materias);

            ps.guardar(p);

        

            return 0;
        }
    }
}